package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.ecs.JournaldLogDriver

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildJournaldLogDriver(initializer: @AwsCdkDsl JournaldLogDriver.Builder.() -> Unit = {}): JournaldLogDriver = JournaldLogDriver.Builder.create().apply(initializer).build()
