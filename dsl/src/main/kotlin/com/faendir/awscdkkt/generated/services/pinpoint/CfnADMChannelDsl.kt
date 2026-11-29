package com.faendir.awscdkkt.generated.services.pinpoint

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pinpoint.CfnADMChannel
import software.amazon.awscdk.services.pinpoint.CfnADMChannelProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnADMChannel(
  id: String,
  props: CfnADMChannelProps,
  initializer: @AwsCdkDsl CfnADMChannel.() -> Unit = {},
): CfnADMChannel = CfnADMChannel(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnADMChannel(id: String, initializer: @AwsCdkDsl CfnADMChannel.Builder.() -> Unit = {}): CfnADMChannel = CfnADMChannel.Builder.create(this, id).apply(initializer).build()
