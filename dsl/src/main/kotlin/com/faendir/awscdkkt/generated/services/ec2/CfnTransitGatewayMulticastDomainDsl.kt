package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnTransitGatewayMulticastDomain
import software.amazon.awscdk.services.ec2.CfnTransitGatewayMulticastDomainProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTransitGatewayMulticastDomain(
  id: String,
  props: CfnTransitGatewayMulticastDomainProps,
  initializer: @AwsCdkDsl CfnTransitGatewayMulticastDomain.() -> Unit = {},
): CfnTransitGatewayMulticastDomain = CfnTransitGatewayMulticastDomain(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTransitGatewayMulticastDomain(id: String, initializer: @AwsCdkDsl CfnTransitGatewayMulticastDomain.Builder.() -> Unit = {}): CfnTransitGatewayMulticastDomain = CfnTransitGatewayMulticastDomain.Builder.create(this, id).apply(initializer).build()
