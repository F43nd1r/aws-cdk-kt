package com.faendir.awscdkkt.generated.interfaces.imagebuilder

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.imagebuilder.ComponentReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildComponentReference(initializer: @AwsCdkDsl ComponentReference.Builder.() -> Unit = {}): ComponentReference = ComponentReference.Builder().apply(initializer).build()
