package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnResourceMetricsConfiguration
import software.amazon.awscdk.services.cloudwatch.CfnResourceMetricsConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResourceMetricsConfiguration(
  id: String,
  props: CfnResourceMetricsConfigurationProps,
  initializer: @AwsCdkDsl CfnResourceMetricsConfiguration.() -> Unit = {},
): CfnResourceMetricsConfiguration = CfnResourceMetricsConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnResourceMetricsConfiguration(id: String, initializer: @AwsCdkDsl CfnResourceMetricsConfiguration.Builder.() -> Unit = {}): CfnResourceMetricsConfiguration = CfnResourceMetricsConfiguration.Builder.create(this, id).apply(initializer).build()
