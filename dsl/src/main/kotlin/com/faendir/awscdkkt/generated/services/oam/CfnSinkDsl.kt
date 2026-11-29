package com.faendir.awscdkkt.generated.services.oam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.oam.CfnSink
import software.amazon.awscdk.services.oam.CfnSinkProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSink(
  id: String,
  props: CfnSinkProps,
  initializer: @AwsCdkDsl CfnSink.() -> Unit = {},
): CfnSink = CfnSink(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSink(id: String, initializer: @AwsCdkDsl CfnSink.Builder.() -> Unit = {}): CfnSink = CfnSink.Builder.create(this, id).apply(initializer).build()
