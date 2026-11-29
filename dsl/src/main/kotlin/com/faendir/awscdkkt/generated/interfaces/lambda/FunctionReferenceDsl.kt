package com.faendir.awscdkkt.generated.interfaces.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.lambda.FunctionReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildFunctionReference(initializer: @AwsCdkDsl FunctionReference.Builder.() -> Unit = {}): FunctionReference = FunctionReference.Builder().apply(initializer).build()
