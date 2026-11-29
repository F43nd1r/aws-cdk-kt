package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.Gateway
import software.amazon.awscdk.services.bedrockagentcore.GatewayProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.gateway(id: String, initializer: @AwsCdkDsl Gateway.() -> Unit = {}): Gateway = Gateway(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.gateway(
  id: String,
  props: GatewayProps,
  initializer: @AwsCdkDsl Gateway.() -> Unit = {},
): Gateway = Gateway(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildGateway(id: String, initializer: @AwsCdkDsl Gateway.Builder.() -> Unit = {}): Gateway = Gateway.Builder.create(this, id).apply(initializer).build()
