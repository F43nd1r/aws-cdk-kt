package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.ecs.JsonFileLogDriver

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildJsonFileLogDriver(initializer: @AwsCdkDsl JsonFileLogDriver.Builder.() -> Unit = {}): JsonFileLogDriver = JsonFileLogDriver.Builder.create().apply(initializer).build()
