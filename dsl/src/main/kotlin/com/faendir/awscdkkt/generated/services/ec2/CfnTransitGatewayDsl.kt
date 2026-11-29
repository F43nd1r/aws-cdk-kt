package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnTransitGateway
import software.amazon.awscdk.services.ec2.CfnTransitGatewayProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTransitGateway(id: String, initializer: @AwsCdkDsl CfnTransitGateway.() -> Unit = {}): CfnTransitGateway = CfnTransitGateway(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTransitGateway(
  id: String,
  props: CfnTransitGatewayProps,
  initializer: @AwsCdkDsl CfnTransitGateway.() -> Unit = {},
): CfnTransitGateway = CfnTransitGateway(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTransitGateway(id: String, initializer: @AwsCdkDsl CfnTransitGateway.Builder.() -> Unit = {}): CfnTransitGateway = CfnTransitGateway.Builder.create(this, id).apply(initializer).build()
