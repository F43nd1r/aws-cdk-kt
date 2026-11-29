package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnTransitGatewayNetworkFunctionAttachment
import software.amazon.awscdk.services.ec2.CfnTransitGatewayNetworkFunctionAttachmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTransitGatewayNetworkFunctionAttachment(
  id: String,
  props: CfnTransitGatewayNetworkFunctionAttachmentProps,
  initializer: @AwsCdkDsl CfnTransitGatewayNetworkFunctionAttachment.() -> Unit = {},
): CfnTransitGatewayNetworkFunctionAttachment = CfnTransitGatewayNetworkFunctionAttachment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTransitGatewayNetworkFunctionAttachment(id: String, initializer: @AwsCdkDsl CfnTransitGatewayNetworkFunctionAttachment.Builder.() -> Unit = {}): CfnTransitGatewayNetworkFunctionAttachment = CfnTransitGatewayNetworkFunctionAttachment.Builder.create(this, id).apply(initializer).build()
