package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.CfnGateway
import software.amazon.awscdk.services.bedrockagentcore.CfnGatewayProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnGateway(
  id: String,
  props: CfnGatewayProps,
  initializer: @AwsCdkDsl CfnGateway.() -> Unit = {},
): CfnGateway = CfnGateway(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnGateway(id: String, initializer: @AwsCdkDsl CfnGateway.Builder.() -> Unit = {}): CfnGateway = CfnGateway.Builder.create(this, id).apply(initializer).build()
