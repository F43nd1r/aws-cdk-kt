package com.faendir.awscdkkt.generated.services.eventsv2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eventsv2.CfnEventBus
import software.amazon.awscdk.services.eventsv2.CfnEventBusProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEventBus(
  id: String,
  props: CfnEventBusProps,
  initializer: @AwsCdkDsl CfnEventBus.() -> Unit = {},
): CfnEventBus = CfnEventBus(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEventBus(id: String, initializer: @AwsCdkDsl CfnEventBus.Builder.() -> Unit = {}): CfnEventBus = CfnEventBus.Builder.create(this, id).apply(initializer).build()
