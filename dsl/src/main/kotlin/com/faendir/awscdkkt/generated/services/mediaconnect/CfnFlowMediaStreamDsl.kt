package com.faendir.awscdkkt.generated.services.mediaconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediaconnect.CfnFlowMediaStream
import software.amazon.awscdk.services.mediaconnect.CfnFlowMediaStreamProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFlowMediaStream(
  id: String,
  props: CfnFlowMediaStreamProps,
  initializer: @AwsCdkDsl CfnFlowMediaStream.() -> Unit = {},
): CfnFlowMediaStream = CfnFlowMediaStream(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFlowMediaStream(id: String, initializer: @AwsCdkDsl CfnFlowMediaStream.Builder.() -> Unit = {}): CfnFlowMediaStream = CfnFlowMediaStream.Builder.create(this, id).apply(initializer).build()
