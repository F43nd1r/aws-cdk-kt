package com.faendir.awscdkkt.generated.services.events.targets

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.events.IApiDestination
import software.amazon.awscdk.services.events.targets.ApiDestination

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildApiDestination(apiDestination: IApiDestination, initializer: @AwsCdkDsl ApiDestination.Builder.() -> Unit = {}): ApiDestination = ApiDestination.Builder.create(apiDestination).apply(initializer).build()
