package com.faendir.awscdkkt.generated.interfaces.eventsv2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.eventsv2.EventSourceReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildEventSourceReference(initializer: @AwsCdkDsl EventSourceReference.Builder.() -> Unit = {}): EventSourceReference = EventSourceReference.Builder().apply(initializer).build()
