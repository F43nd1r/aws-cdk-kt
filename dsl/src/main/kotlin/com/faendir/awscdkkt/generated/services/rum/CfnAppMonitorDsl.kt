package com.faendir.awscdkkt.generated.services.rum

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.rum.CfnAppMonitor
import software.amazon.awscdk.services.rum.CfnAppMonitorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAppMonitor(
  id: String,
  props: CfnAppMonitorProps,
  initializer: @AwsCdkDsl CfnAppMonitor.() -> Unit = {},
): CfnAppMonitor = CfnAppMonitor(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAppMonitor(id: String, initializer: @AwsCdkDsl CfnAppMonitor.Builder.() -> Unit = {}): CfnAppMonitor = CfnAppMonitor.Builder.create(this, id).apply(initializer).build()
