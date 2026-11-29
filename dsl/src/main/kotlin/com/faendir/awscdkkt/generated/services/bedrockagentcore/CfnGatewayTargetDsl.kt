package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.CfnGatewayTarget
import software.amazon.awscdk.services.bedrockagentcore.CfnGatewayTargetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnGatewayTarget(
  id: String,
  props: CfnGatewayTargetProps,
  initializer: @AwsCdkDsl CfnGatewayTarget.() -> Unit = {},
): CfnGatewayTarget = CfnGatewayTarget(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnGatewayTarget(id: String, initializer: @AwsCdkDsl CfnGatewayTarget.Builder.() -> Unit = {}): CfnGatewayTarget = CfnGatewayTarget.Builder.create(this, id).apply(initializer).build()
