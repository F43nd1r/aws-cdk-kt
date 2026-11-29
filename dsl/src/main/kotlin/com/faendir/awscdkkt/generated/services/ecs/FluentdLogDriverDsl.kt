package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.ecs.FluentdLogDriver

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildFluentdLogDriver(initializer: @AwsCdkDsl FluentdLogDriver.Builder.() -> Unit = {}): FluentdLogDriver = FluentdLogDriver.Builder.create().apply(initializer).build()
