package com.faendir.awscdkkt.generated.services.lambda.eventsources

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.eventsources.ApiEventSource

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildApiEventSource(
  method: String,
  path: String,
  initializer: @AwsCdkDsl ApiEventSource.Builder.() -> Unit = {},
): ApiEventSource = ApiEventSource.Builder.create(method, path).apply(initializer).build()
