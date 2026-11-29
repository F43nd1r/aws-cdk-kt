package com.faendir.awscdkkt.generated.services.iot

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iot.CfnThingType
import software.amazon.awscdk.services.iot.CfnThingTypeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnThingType(id: String, initializer: @AwsCdkDsl CfnThingType.() -> Unit = {}): CfnThingType = CfnThingType(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnThingType(
  id: String,
  props: CfnThingTypeProps,
  initializer: @AwsCdkDsl CfnThingType.() -> Unit = {},
): CfnThingType = CfnThingType(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnThingType(id: String, initializer: @AwsCdkDsl CfnThingType.Builder.() -> Unit = {}): CfnThingType = CfnThingType.Builder.create(this, id).apply(initializer).build()
