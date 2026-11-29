package com.faendir.awscdkkt.generated.interfaces.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.lambda.RuntimeReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildRuntimeReference(initializer: @AwsCdkDsl RuntimeReference.Builder.() -> Unit = {}): RuntimeReference = RuntimeReference.Builder().apply(initializer).build()
