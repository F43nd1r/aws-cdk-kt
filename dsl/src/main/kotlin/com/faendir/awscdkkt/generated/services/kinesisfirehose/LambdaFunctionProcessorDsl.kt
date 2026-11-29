package com.faendir.awscdkkt.generated.services.kinesisfirehose

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.kinesisfirehose.LambdaFunctionProcessor
import software.amazon.awscdk.services.lambda.IFunction

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildLambdaFunctionProcessor(lambdaFunction: IFunction, initializer: @AwsCdkDsl LambdaFunctionProcessor.Builder.() -> Unit = {}): LambdaFunctionProcessor = LambdaFunctionProcessor.Builder.create(lambdaFunction).apply(initializer).build()
