package com.faendir.awscdkkt.generated.services.events

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.events.EventPattern

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildEventPattern(initializer: @AwsCdkDsl EventPattern.Builder.() -> Unit = {}): EventPattern = EventPattern.Builder().apply(initializer).build()
