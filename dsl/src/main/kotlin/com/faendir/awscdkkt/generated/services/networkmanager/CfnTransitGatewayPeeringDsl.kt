package com.faendir.awscdkkt.generated.services.networkmanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.networkmanager.CfnTransitGatewayPeering
import software.amazon.awscdk.services.networkmanager.CfnTransitGatewayPeeringProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTransitGatewayPeering(
  id: String,
  props: CfnTransitGatewayPeeringProps,
  initializer: @AwsCdkDsl CfnTransitGatewayPeering.() -> Unit = {},
): CfnTransitGatewayPeering = CfnTransitGatewayPeering(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTransitGatewayPeering(id: String, initializer: @AwsCdkDsl CfnTransitGatewayPeering.Builder.() -> Unit = {}): CfnTransitGatewayPeering = CfnTransitGatewayPeering.Builder.create(this, id).apply(initializer).build()
