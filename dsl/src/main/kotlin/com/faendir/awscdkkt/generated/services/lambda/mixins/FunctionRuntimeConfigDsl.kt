package com.faendir.awscdkkt.generated.services.lambda.mixins

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.lambda.mixins.FunctionRuntimeConfig

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildFunctionRuntimeConfig(initializer: @AwsCdkDsl FunctionRuntimeConfig.Builder.() -> Unit = {}): FunctionRuntimeConfig = FunctionRuntimeConfig.Builder.create().apply(initializer).build()
