package com.faendir.awscdkkt.generated.interfaces

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.ResourceEnvironment

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildResourceEnvironment(initializer: @AwsCdkDsl ResourceEnvironment.Builder.() -> Unit = {}): ResourceEnvironment = ResourceEnvironment.Builder().apply(initializer).build()
