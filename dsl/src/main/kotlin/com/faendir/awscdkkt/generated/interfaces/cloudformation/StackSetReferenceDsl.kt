package com.faendir.awscdkkt.generated.interfaces.cloudformation

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.cloudformation.StackSetReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildStackSetReference(initializer: @AwsCdkDsl StackSetReference.Builder.() -> Unit = {}): StackSetReference = StackSetReference.Builder().apply(initializer).build()
