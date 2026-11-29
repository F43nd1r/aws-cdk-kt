package com.faendir.awscdkkt.generated.services.appmesh

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appmesh.CfnVirtualGateway
import software.amazon.awscdk.services.appmesh.CfnVirtualGatewayProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVirtualGateway(
  id: String,
  props: CfnVirtualGatewayProps,
  initializer: @AwsCdkDsl CfnVirtualGateway.() -> Unit = {},
): CfnVirtualGateway = CfnVirtualGateway(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVirtualGateway(id: String, initializer: @AwsCdkDsl CfnVirtualGateway.Builder.() -> Unit = {}): CfnVirtualGateway = CfnVirtualGateway.Builder.create(this, id).apply(initializer).build()
