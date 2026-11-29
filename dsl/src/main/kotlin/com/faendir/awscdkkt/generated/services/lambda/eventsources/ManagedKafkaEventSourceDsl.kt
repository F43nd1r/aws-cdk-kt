package com.faendir.awscdkkt.generated.services.lambda.eventsources

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.lambda.eventsources.ManagedKafkaEventSource

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildManagedKafkaEventSource(initializer: @AwsCdkDsl ManagedKafkaEventSource.Builder.() -> Unit = {}): ManagedKafkaEventSource = ManagedKafkaEventSource.Builder.create().apply(initializer).build()
