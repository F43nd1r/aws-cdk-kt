package com.faendir.awscdkkt.generated.services.lambda.eventsources

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.lambda.eventsources.SqsEventSource
import software.amazon.awscdk.services.sqs.IQueue

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSqsEventSource(queue: IQueue, initializer: @AwsCdkDsl SqsEventSource.Builder.() -> Unit = {}): SqsEventSource = SqsEventSource.Builder.create(queue).apply(initializer).build()
