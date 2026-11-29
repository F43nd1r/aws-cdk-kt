package com.faendir.awscdkkt.generated.services.pinpoint

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pinpoint.CfnAPNSChannel
import software.amazon.awscdk.services.pinpoint.CfnAPNSChannelProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAPNSChannel(
  id: String,
  props: CfnAPNSChannelProps,
  initializer: @AwsCdkDsl CfnAPNSChannel.() -> Unit = {},
): CfnAPNSChannel = CfnAPNSChannel(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAPNSChannel(id: String, initializer: @AwsCdkDsl CfnAPNSChannel.Builder.() -> Unit = {}): CfnAPNSChannel = CfnAPNSChannel.Builder.create(this, id).apply(initializer).build()
