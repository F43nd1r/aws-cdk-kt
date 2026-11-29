package com.faendir.awscdkkt.generated.pipelines

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.pipelines.ManualApprovalStep

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildManualApprovalStep(id: String, initializer: @AwsCdkDsl ManualApprovalStep.Builder.() -> Unit = {}): ManualApprovalStep = ManualApprovalStep.Builder.create(id).apply(initializer).build()
