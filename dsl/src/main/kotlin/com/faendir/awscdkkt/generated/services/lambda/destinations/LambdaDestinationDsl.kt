package com.faendir.awscdkkt.generated.services.lambda.destinations

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.lambda.IFunction
import software.amazon.awscdk.services.lambda.destinations.LambdaDestination

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildLambdaDestination(fn: IFunction, initializer: @AwsCdkDsl LambdaDestination.Builder.() -> Unit = {}): LambdaDestination = LambdaDestination.Builder.create(fn).apply(initializer).build()
