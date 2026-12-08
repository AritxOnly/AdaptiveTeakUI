package com.aritxonly.teakui.compiler

import org.jetbrains.kotlin.compiler.plugin.CompilerPluginRegistrar
import org.jetbrains.kotlin.compiler.plugin.ExperimentalCompilerApi
import org.jetbrains.kotlin.config.CompilerConfiguration
import org.jetbrains.kotlin.diagnostics.DiagnosticReporter
import org.jetbrains.kotlin.diagnostics.reportOn
import org.jetbrains.kotlin.fir.FirSession
import org.jetbrains.kotlin.fir.analysis.checkers.MppCheckerKind
import org.jetbrains.kotlin.fir.analysis.checkers.context.CheckerContext
import org.jetbrains.kotlin.fir.analysis.checkers.expression.ExpressionCheckers
import org.jetbrains.kotlin.fir.analysis.checkers.expression.FirFunctionCallChecker
import org.jetbrains.kotlin.diagnostics.KtDiagnosticsContainer
import org.jetbrains.kotlin.diagnostics.KtDiagnosticFactoryToRendererMap
import org.jetbrains.kotlin.diagnostics.error1
import org.jetbrains.kotlin.diagnostics.rendering.BaseDiagnosticRendererFactory
import org.jetbrains.kotlin.diagnostics.KtDiagnosticRenderers
import org.jetbrains.kotlin.psi.KtExpression
import org.jetbrains.kotlin.fir.analysis.extensions.FirAdditionalCheckersExtension
import org.jetbrains.kotlin.fir.expressions.FirExpressionEvaluator
import org.jetbrains.kotlin.fir.expressions.FirFunctionCall
import org.jetbrains.kotlin.fir.expressions.PrivateConstantEvaluatorAPI
import org.jetbrains.kotlin.fir.expressions.FirLiteralExpression
import org.jetbrains.kotlin.fir.extensions.FirExtensionRegistrar
import org.jetbrains.kotlin.fir.extensions.FirExtensionRegistrarAdapter
import org.jetbrains.kotlin.fir.references.toResolvedNamedFunctionSymbol
import org.jetbrains.kotlin.fir.resultOrNull
import org.jetbrains.kotlin.name.CallableId
import org.jetbrains.kotlin.name.FqName
import org.jetbrains.kotlin.name.Name

@OptIn(ExperimentalCompilerApi::class)
class SegmentCompilerPlugin : CompilerPluginRegistrar() {
    override val pluginId = "com.aritxonly.teakui.segment"
    override val supportsK2 = true

    override fun ExtensionStorage.registerExtensions(configuration: CompilerConfiguration) {
        FirExtensionRegistrarAdapter.registerExtension(object : FirExtensionRegistrar() {
            override fun ExtensionRegistrarContext.configurePlugin() {
                registerDiagnosticContainers(SegmentErrors)
                +::SegmentCheckers
            }
        })
    }
}

private class SegmentCheckers(session: FirSession) : FirAdditionalCheckersExtension(session) {
    override val expressionCheckers = object : ExpressionCheckers() {
        override val functionCallCheckers = setOf(SegmentLimitChecker)
    }
}

@OptIn(PrivateConstantEvaluatorAPI::class)
private object SegmentLimitChecker : FirFunctionCallChecker(MppCheckerKind.Common) {
    private val conversion = CallableId(FqName("com.aritxonly.teakui"), Name.identifier("toSegmentMaxDisplayNumber"))

    context(context: CheckerContext, reporter: DiagnosticReporter)
    override fun check(expression: FirFunctionCall) {
        if (expression.calleeReference.toResolvedNamedFunctionSymbol()?.callableId != conversion) return
        val receiver = expression.extensionReceiver ?: return
        val literal = receiver as? FirLiteralExpression ?: FirExpressionEvaluator.evaluateExpression(receiver, context.session)
            ?.resultOrNull<FirLiteralExpression>()
        // Kotlin may still store a contextually typed integer literal as Long during FIR checks.
        val value = (literal?.value as? Number)?.toInt() ?: return
        if (value <= 0 || value % 2 == 0) {
            reporter.reportOn(receiver.source ?: expression.source, SegmentErrors.INVALID_SEGMENT_MAX_DISPLAY, value)
        }
    }
}

private object SegmentErrors : KtDiagnosticsContainer() {
    val INVALID_SEGMENT_MAX_DISPLAY by error1<KtExpression, Int>()
    override fun getRendererFactory(): BaseDiagnosticRendererFactory = SegmentMessages
}

private object SegmentMessages : BaseDiagnosticRendererFactory() {
    override val MAP by KtDiagnosticFactoryToRendererMap("AdaptiveTeakUI") {
        it.put(SegmentErrors.INVALID_SEGMENT_MAX_DISPLAY, "Segment maxDisplay must be a positive odd integer, got {0}", KtDiagnosticRenderers.TO_STRING)
    }
}
