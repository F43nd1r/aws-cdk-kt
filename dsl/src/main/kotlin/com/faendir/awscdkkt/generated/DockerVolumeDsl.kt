package com.faendir.awscdkkt.generated

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.DockerVolume

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDockerVolume(initializer: @AwsCdkDsl DockerVolume.Builder.() -> Unit = {}): DockerVolume = DockerVolume.Builder().apply(initializer).build()
