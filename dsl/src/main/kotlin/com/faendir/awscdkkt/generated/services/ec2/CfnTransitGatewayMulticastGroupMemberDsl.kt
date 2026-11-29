package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnTransitGatewayMulticastGroupMember
import software.amazon.awscdk.services.ec2.CfnTransitGatewayMulticastGroupMemberProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTransitGatewayMulticastGroupMember(
  id: String,
  props: CfnTransitGatewayMulticastGroupMemberProps,
  initializer: @AwsCdkDsl CfnTransitGatewayMulticastGroupMember.() -> Unit = {},
): CfnTransitGatewayMulticastGroupMember = CfnTransitGatewayMulticastGroupMember(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTransitGatewayMulticastGroupMember(id: String, initializer: @AwsCdkDsl CfnTransitGatewayMulticastGroupMember.Builder.() -> Unit = {}): CfnTransitGatewayMulticastGroupMember = CfnTransitGatewayMulticastGroupMember.Builder.create(this, id).apply(initializer).build()
