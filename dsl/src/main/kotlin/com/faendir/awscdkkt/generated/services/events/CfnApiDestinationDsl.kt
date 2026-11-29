package com.faendir.awscdkkt.generated.services.events

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.events.CfnApiDestination
import software.amazon.awscdk.services.events.CfnApiDestinationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnApiDestination(
  id: String,
  props: CfnApiDestinationProps,
  initializer: @AwsCdkDsl CfnApiDestination.() -> Unit = {},
): CfnApiDestination = CfnApiDestination(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnApiDestination(id: String, initializer: @AwsCdkDsl CfnApiDestination.Builder.() -> Unit = {}): CfnApiDestination = CfnApiDestination.Builder.create(this, id).apply(initializer).build()
