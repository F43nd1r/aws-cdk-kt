package com.faendir.awscdkkt.generated.services.kinesis

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.kinesis.StreamAttributes

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildStreamAttributes(initializer: @AwsCdkDsl StreamAttributes.Builder.() -> Unit = {}): StreamAttributes = StreamAttributes.Builder().apply(initializer).build()
