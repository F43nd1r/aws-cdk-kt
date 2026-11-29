package com.faendir.awscdkkt.generated.interfaces.sam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.sam.FunctionReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildFunctionReference(initializer: @AwsCdkDsl FunctionReference.Builder.() -> Unit = {}): FunctionReference = FunctionReference.Builder().apply(initializer).build()
