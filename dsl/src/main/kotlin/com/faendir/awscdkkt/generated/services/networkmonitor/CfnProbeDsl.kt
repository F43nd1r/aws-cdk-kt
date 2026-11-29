package com.faendir.awscdkkt.generated.services.networkmonitor

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.networkmonitor.CfnProbe
import software.amazon.awscdk.services.networkmonitor.CfnProbeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnProbe(
  id: String,
  props: CfnProbeProps,
  initializer: @AwsCdkDsl CfnProbe.() -> Unit = {},
): CfnProbe = CfnProbe(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnProbe(id: String, initializer: @AwsCdkDsl CfnProbe.Builder.() -> Unit = {}): CfnProbe = CfnProbe.Builder.create(this, id).apply(initializer).build()
