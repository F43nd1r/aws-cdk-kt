package com.faendir.awscdkkt.generated.interfaces.cloudformation

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.cloudformation.CustomResourceReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildCustomResourceReference(initializer: @AwsCdkDsl CustomResourceReference.Builder.() -> Unit = {}): CustomResourceReference = CustomResourceReference.Builder().apply(initializer).build()
