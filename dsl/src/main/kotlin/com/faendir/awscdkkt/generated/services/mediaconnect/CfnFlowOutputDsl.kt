package com.faendir.awscdkkt.generated.services.mediaconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediaconnect.CfnFlowOutput
import software.amazon.awscdk.services.mediaconnect.CfnFlowOutputProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFlowOutput(
  id: String,
  props: CfnFlowOutputProps,
  initializer: @AwsCdkDsl CfnFlowOutput.() -> Unit = {},
): CfnFlowOutput = CfnFlowOutput(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFlowOutput(id: String, initializer: @AwsCdkDsl CfnFlowOutput.Builder.() -> Unit = {}): CfnFlowOutput = CfnFlowOutput.Builder.create(this, id).apply(initializer).build()
