package com.faendir.awscdkkt.generated.services.opsworks

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.opsworks.CfnLayer
import software.amazon.awscdk.services.opsworks.CfnLayerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLayer(
  id: String,
  props: CfnLayerProps,
  initializer: @AwsCdkDsl CfnLayer.() -> Unit = {},
): CfnLayer = CfnLayer(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLayer(id: String, initializer: @AwsCdkDsl CfnLayer.Builder.() -> Unit = {}): CfnLayer = CfnLayer.Builder.create(this, id).apply(initializer).build()
