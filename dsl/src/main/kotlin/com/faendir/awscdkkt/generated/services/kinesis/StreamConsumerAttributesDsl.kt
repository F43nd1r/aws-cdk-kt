package com.faendir.awscdkkt.generated.services.kinesis

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.kinesis.StreamConsumerAttributes

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildStreamConsumerAttributes(initializer: @AwsCdkDsl StreamConsumerAttributes.Builder.() -> Unit = {}): StreamConsumerAttributes = StreamConsumerAttributes.Builder().apply(initializer).build()
