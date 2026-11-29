package com.faendir.awscdkkt.generated.services.kinesisvideo

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.kinesisvideo.CfnSignalingChannel
import software.amazon.awscdk.services.kinesisvideo.CfnSignalingChannelProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSignalingChannel(id: String, initializer: @AwsCdkDsl CfnSignalingChannel.() -> Unit = {}): CfnSignalingChannel = CfnSignalingChannel(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSignalingChannel(
  id: String,
  props: CfnSignalingChannelProps,
  initializer: @AwsCdkDsl CfnSignalingChannel.() -> Unit = {},
): CfnSignalingChannel = CfnSignalingChannel(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSignalingChannel(id: String, initializer: @AwsCdkDsl CfnSignalingChannel.Builder.() -> Unit = {}): CfnSignalingChannel = CfnSignalingChannel.Builder.create(this, id).apply(initializer).build()
