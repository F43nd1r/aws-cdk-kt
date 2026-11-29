package com.faendir.awscdkkt.generated.services.chime

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.chime.CfnChannelFlow
import software.amazon.awscdk.services.chime.CfnChannelFlowProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnChannelFlow(
  id: String,
  props: CfnChannelFlowProps,
  initializer: @AwsCdkDsl CfnChannelFlow.() -> Unit = {},
): CfnChannelFlow = CfnChannelFlow(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnChannelFlow(id: String, initializer: @AwsCdkDsl CfnChannelFlow.Builder.() -> Unit = {}): CfnChannelFlow = CfnChannelFlow.Builder.create(this, id).apply(initializer).build()
