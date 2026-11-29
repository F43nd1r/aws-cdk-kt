package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnTransitGatewayAttachmentNatConfiguration
import software.amazon.awscdk.services.ec2.CfnTransitGatewayAttachmentNatConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTransitGatewayAttachmentNatConfiguration(
  id: String,
  props: CfnTransitGatewayAttachmentNatConfigurationProps,
  initializer: @AwsCdkDsl CfnTransitGatewayAttachmentNatConfiguration.() -> Unit = {},
): CfnTransitGatewayAttachmentNatConfiguration = CfnTransitGatewayAttachmentNatConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTransitGatewayAttachmentNatConfiguration(id: String, initializer: @AwsCdkDsl CfnTransitGatewayAttachmentNatConfiguration.Builder.() -> Unit = {}): CfnTransitGatewayAttachmentNatConfiguration = CfnTransitGatewayAttachmentNatConfiguration.Builder.create(this, id).apply(initializer).build()
