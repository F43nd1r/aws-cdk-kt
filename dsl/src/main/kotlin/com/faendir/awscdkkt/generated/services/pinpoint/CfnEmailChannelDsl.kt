package com.faendir.awscdkkt.generated.services.pinpoint

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pinpoint.CfnEmailChannel
import software.amazon.awscdk.services.pinpoint.CfnEmailChannelProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEmailChannel(
  id: String,
  props: CfnEmailChannelProps,
  initializer: @AwsCdkDsl CfnEmailChannel.() -> Unit = {},
): CfnEmailChannel = CfnEmailChannel(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEmailChannel(id: String, initializer: @AwsCdkDsl CfnEmailChannel.Builder.() -> Unit = {}): CfnEmailChannel = CfnEmailChannel.Builder.create(this, id).apply(initializer).build()
