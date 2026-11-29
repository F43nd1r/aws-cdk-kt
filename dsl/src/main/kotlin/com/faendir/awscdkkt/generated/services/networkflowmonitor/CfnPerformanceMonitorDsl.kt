package com.faendir.awscdkkt.generated.services.networkflowmonitor

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.networkflowmonitor.CfnPerformanceMonitor
import software.amazon.awscdk.services.networkflowmonitor.CfnPerformanceMonitorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPerformanceMonitor(
  id: String,
  props: CfnPerformanceMonitorProps,
  initializer: @AwsCdkDsl CfnPerformanceMonitor.() -> Unit = {},
): CfnPerformanceMonitor = CfnPerformanceMonitor(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPerformanceMonitor(id: String, initializer: @AwsCdkDsl CfnPerformanceMonitor.Builder.() -> Unit = {}): CfnPerformanceMonitor = CfnPerformanceMonitor.Builder.create(this, id).apply(initializer).build()
