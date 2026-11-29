package com.faendir.awscdkkt.generated.interfaces.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.ec2.VolumeReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildVolumeReference(initializer: @AwsCdkDsl VolumeReference.Builder.() -> Unit = {}): VolumeReference = VolumeReference.Builder().apply(initializer).build()
