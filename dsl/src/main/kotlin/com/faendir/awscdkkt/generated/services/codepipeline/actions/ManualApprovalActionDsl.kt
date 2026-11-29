package com.faendir.awscdkkt.generated.services.codepipeline.actions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.codepipeline.actions.ManualApprovalAction

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildManualApprovalAction(initializer: @AwsCdkDsl ManualApprovalAction.Builder.() -> Unit = {}): ManualApprovalAction = ManualApprovalAction.Builder.create().apply(initializer).build()
