package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnTransitGatewayPeeringAttachment
import software.amazon.awscdk.services.ec2.CfnTransitGatewayPeeringAttachmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTransitGatewayPeeringAttachment(
  id: String,
  props: CfnTransitGatewayPeeringAttachmentProps,
  initializer: @AwsCdkDsl CfnTransitGatewayPeeringAttachment.() -> Unit = {},
): CfnTransitGatewayPeeringAttachment = CfnTransitGatewayPeeringAttachment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTransitGatewayPeeringAttachment(id: String, initializer: @AwsCdkDsl CfnTransitGatewayPeeringAttachment.Builder.() -> Unit = {}): CfnTransitGatewayPeeringAttachment = CfnTransitGatewayPeeringAttachment.Builder.create(this, id).apply(initializer).build()
