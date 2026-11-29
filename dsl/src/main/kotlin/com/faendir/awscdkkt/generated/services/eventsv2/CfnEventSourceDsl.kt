package com.faendir.awscdkkt.generated.services.eventsv2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eventsv2.CfnEventSource
import software.amazon.awscdk.services.eventsv2.CfnEventSourceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEventSource(
  id: String,
  props: CfnEventSourceProps,
  initializer: @AwsCdkDsl CfnEventSource.() -> Unit = {},
): CfnEventSource = CfnEventSource(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEventSource(id: String, initializer: @AwsCdkDsl CfnEventSource.Builder.() -> Unit = {}): CfnEventSource = CfnEventSource.Builder.create(this, id).apply(initializer).build()
