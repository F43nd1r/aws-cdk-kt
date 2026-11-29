package com.faendir.awscdkkt.generated.services.mediaconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediaconnect.CfnFlowVpcInterface
import software.amazon.awscdk.services.mediaconnect.CfnFlowVpcInterfaceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFlowVpcInterface(
  id: String,
  props: CfnFlowVpcInterfaceProps,
  initializer: @AwsCdkDsl CfnFlowVpcInterface.() -> Unit = {},
): CfnFlowVpcInterface = CfnFlowVpcInterface(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFlowVpcInterface(id: String, initializer: @AwsCdkDsl CfnFlowVpcInterface.Builder.() -> Unit = {}): CfnFlowVpcInterface = CfnFlowVpcInterface.Builder.create(this, id).apply(initializer).build()
