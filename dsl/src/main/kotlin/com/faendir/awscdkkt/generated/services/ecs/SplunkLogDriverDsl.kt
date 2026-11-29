package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.ecs.SplunkLogDriver

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSplunkLogDriver(initializer: @AwsCdkDsl SplunkLogDriver.Builder.() -> Unit = {}): SplunkLogDriver = SplunkLogDriver.Builder.create().apply(initializer).build()
