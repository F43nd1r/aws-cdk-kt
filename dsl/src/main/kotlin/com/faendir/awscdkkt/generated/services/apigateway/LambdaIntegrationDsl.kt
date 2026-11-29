package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.LambdaIntegration
import software.amazon.awscdk.services.lambda.IFunction

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildLambdaIntegration(handler: IFunction, initializer: @AwsCdkDsl LambdaIntegration.Builder.() -> Unit = {}): LambdaIntegration = LambdaIntegration.Builder.create(handler).apply(initializer).build()
