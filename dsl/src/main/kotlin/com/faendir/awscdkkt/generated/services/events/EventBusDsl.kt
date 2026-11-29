package com.faendir.awscdkkt.generated.services.events

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.events.EventBus
import software.amazon.awscdk.services.events.EventBusProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.eventBus(id: String, initializer: @AwsCdkDsl EventBus.() -> Unit = {}): EventBus = EventBus(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.eventBus(
  id: String,
  props: EventBusProps,
  initializer: @AwsCdkDsl EventBus.() -> Unit = {},
): EventBus = EventBus(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildEventBus(id: String, initializer: @AwsCdkDsl EventBus.Builder.() -> Unit = {}): EventBus = EventBus.Builder.create(this, id).apply(initializer).build()
