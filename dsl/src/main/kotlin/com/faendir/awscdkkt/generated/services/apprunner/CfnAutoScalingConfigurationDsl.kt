package com.faendir.awscdkkt.generated.services.apprunner

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apprunner.CfnAutoScalingConfiguration
import software.amazon.awscdk.services.apprunner.CfnAutoScalingConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAutoScalingConfiguration(id: String, initializer: @AwsCdkDsl CfnAutoScalingConfiguration.() -> Unit = {}): CfnAutoScalingConfiguration = CfnAutoScalingConfiguration(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAutoScalingConfiguration(
  id: String,
  props: CfnAutoScalingConfigurationProps,
  initializer: @AwsCdkDsl CfnAutoScalingConfiguration.() -> Unit = {},
): CfnAutoScalingConfiguration = CfnAutoScalingConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAutoScalingConfiguration(id: String, initializer: @AwsCdkDsl CfnAutoScalingConfiguration.Builder.() -> Unit = {}): CfnAutoScalingConfiguration = CfnAutoScalingConfiguration.Builder.create(this, id).apply(initializer).build()
