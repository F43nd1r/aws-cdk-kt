package com.faendir.awscdkkt.generated.services.directconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.directconnect.CfnDirectConnectGateway
import software.amazon.awscdk.services.directconnect.CfnDirectConnectGatewayProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDirectConnectGateway(
  id: String,
  props: CfnDirectConnectGatewayProps,
  initializer: @AwsCdkDsl CfnDirectConnectGateway.() -> Unit = {},
): CfnDirectConnectGateway = CfnDirectConnectGateway(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDirectConnectGateway(id: String, initializer: @AwsCdkDsl CfnDirectConnectGateway.Builder.() -> Unit = {}): CfnDirectConnectGateway = CfnDirectConnectGateway.Builder.create(this, id).apply(initializer).build()
