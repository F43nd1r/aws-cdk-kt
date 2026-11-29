package com.faendir.awscdkkt.generated.services.rtbfabric

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.rtbfabric.CfnRequesterGateway
import software.amazon.awscdk.services.rtbfabric.CfnRequesterGatewayProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRequesterGateway(
  id: String,
  props: CfnRequesterGatewayProps,
  initializer: @AwsCdkDsl CfnRequesterGateway.() -> Unit = {},
): CfnRequesterGateway = CfnRequesterGateway(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRequesterGateway(id: String, initializer: @AwsCdkDsl CfnRequesterGateway.Builder.() -> Unit = {}): CfnRequesterGateway = CfnRequesterGateway.Builder.create(this, id).apply(initializer).build()
