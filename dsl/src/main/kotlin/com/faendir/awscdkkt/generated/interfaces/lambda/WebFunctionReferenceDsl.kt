package com.faendir.awscdkkt.generated.interfaces.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.lambda.WebFunctionReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildWebFunctionReference(initializer: @AwsCdkDsl WebFunctionReference.Builder.() -> Unit = {}): WebFunctionReference = WebFunctionReference.Builder().apply(initializer).build()
