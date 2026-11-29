package com.faendir.awscdkkt.generated.services.lambda.eventsources

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.lambda.eventsources.SqsEventSourceProps

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSqsEventSourceProps(initializer: @AwsCdkDsl SqsEventSourceProps.Builder.() -> Unit = {}): SqsEventSourceProps = SqsEventSourceProps.Builder().apply(initializer).build()
