package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnClusterSchedulerConfig
import software.amazon.awscdk.services.sagemaker.CfnClusterSchedulerConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnClusterSchedulerConfig(
  id: String,
  props: CfnClusterSchedulerConfigProps,
  initializer: @AwsCdkDsl CfnClusterSchedulerConfig.() -> Unit = {},
): CfnClusterSchedulerConfig = CfnClusterSchedulerConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnClusterSchedulerConfig(id: String, initializer: @AwsCdkDsl CfnClusterSchedulerConfig.Builder.() -> Unit = {}): CfnClusterSchedulerConfig = CfnClusterSchedulerConfig.Builder.create(this, id).apply(initializer).build()
