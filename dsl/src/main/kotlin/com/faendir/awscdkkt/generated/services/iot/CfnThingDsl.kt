package com.faendir.awscdkkt.generated.services.iot

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iot.CfnThing
import software.amazon.awscdk.services.iot.CfnThingProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnThing(id: String, initializer: @AwsCdkDsl CfnThing.() -> Unit = {}): CfnThing = CfnThing(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnThing(
  id: String,
  props: CfnThingProps,
  initializer: @AwsCdkDsl CfnThing.() -> Unit = {},
): CfnThing = CfnThing(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnThing(id: String, initializer: @AwsCdkDsl CfnThing.Builder.() -> Unit = {}): CfnThing = CfnThing.Builder.create(this, id).apply(initializer).build()
