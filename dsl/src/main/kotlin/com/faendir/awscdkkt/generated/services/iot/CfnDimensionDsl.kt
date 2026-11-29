package com.faendir.awscdkkt.generated.services.iot

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iot.CfnDimension
import software.amazon.awscdk.services.iot.CfnDimensionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDimension(
  id: String,
  props: CfnDimensionProps,
  initializer: @AwsCdkDsl CfnDimension.() -> Unit = {},
): CfnDimension = CfnDimension(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDimension(id: String, initializer: @AwsCdkDsl CfnDimension.Builder.() -> Unit = {}): CfnDimension = CfnDimension.Builder.create(this, id).apply(initializer).build()
