package com.faendir.awscdkkt.generated.interfaces.imagebuilder

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.imagebuilder.ImageReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildImageReference(initializer: @AwsCdkDsl ImageReference.Builder.() -> Unit = {}): ImageReference = ImageReference.Builder().apply(initializer).build()
