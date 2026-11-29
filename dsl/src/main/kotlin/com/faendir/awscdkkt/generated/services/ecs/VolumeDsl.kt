package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.ecs.Volume

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildVolume(initializer: @AwsCdkDsl Volume.Builder.() -> Unit = {}): Volume = Volume.Builder().apply(initializer).build()
