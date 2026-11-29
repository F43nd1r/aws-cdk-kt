package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.EventInvokeConfig
import software.amazon.awscdk.services.lambda.EventInvokeConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.eventInvokeConfig(
  id: String,
  props: EventInvokeConfigProps,
  initializer: @AwsCdkDsl EventInvokeConfig.() -> Unit = {},
): EventInvokeConfig = EventInvokeConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildEventInvokeConfig(id: String, initializer: @AwsCdkDsl EventInvokeConfig.Builder.() -> Unit = {}): EventInvokeConfig = EventInvokeConfig.Builder.create(this, id).apply(initializer).build()
