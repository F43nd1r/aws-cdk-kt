package com.faendir.awscdkkt.generated.interfaces.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.lambda.EventSourceMappingReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildEventSourceMappingReference(initializer: @AwsCdkDsl EventSourceMappingReference.Builder.() -> Unit = {}): EventSourceMappingReference = EventSourceMappingReference.Builder().apply(initializer).build()
