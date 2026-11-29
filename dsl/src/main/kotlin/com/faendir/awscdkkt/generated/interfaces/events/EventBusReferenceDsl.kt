package com.faendir.awscdkkt.generated.interfaces.events

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.events.EventBusReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildEventBusReference(initializer: @AwsCdkDsl EventBusReference.Builder.() -> Unit = {}): EventBusReference = EventBusReference.Builder().apply(initializer).build()
