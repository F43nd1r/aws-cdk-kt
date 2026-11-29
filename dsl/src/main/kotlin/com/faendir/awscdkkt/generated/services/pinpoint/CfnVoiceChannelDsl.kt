package com.faendir.awscdkkt.generated.services.pinpoint

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pinpoint.CfnVoiceChannel
import software.amazon.awscdk.services.pinpoint.CfnVoiceChannelProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVoiceChannel(
  id: String,
  props: CfnVoiceChannelProps,
  initializer: @AwsCdkDsl CfnVoiceChannel.() -> Unit = {},
): CfnVoiceChannel = CfnVoiceChannel(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVoiceChannel(id: String, initializer: @AwsCdkDsl CfnVoiceChannel.Builder.() -> Unit = {}): CfnVoiceChannel = CfnVoiceChannel.Builder.create(this, id).apply(initializer).build()
