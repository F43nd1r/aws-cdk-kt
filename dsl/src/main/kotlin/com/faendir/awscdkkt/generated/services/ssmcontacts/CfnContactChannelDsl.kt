package com.faendir.awscdkkt.generated.services.ssmcontacts

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ssmcontacts.CfnContactChannel
import software.amazon.awscdk.services.ssmcontacts.CfnContactChannelProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnContactChannel(
  id: String,
  props: CfnContactChannelProps,
  initializer: @AwsCdkDsl CfnContactChannel.() -> Unit = {},
): CfnContactChannel = CfnContactChannel(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnContactChannel(id: String, initializer: @AwsCdkDsl CfnContactChannel.Builder.() -> Unit = {}): CfnContactChannel = CfnContactChannel.Builder.create(this, id).apply(initializer).build()
