package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnAIWorkloadConfig
import software.amazon.awscdk.services.sagemaker.CfnAIWorkloadConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAIWorkloadConfig(
  id: String,
  props: CfnAIWorkloadConfigProps,
  initializer: @AwsCdkDsl CfnAIWorkloadConfig.() -> Unit = {},
): CfnAIWorkloadConfig = CfnAIWorkloadConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAIWorkloadConfig(id: String, initializer: @AwsCdkDsl CfnAIWorkloadConfig.Builder.() -> Unit = {}): CfnAIWorkloadConfig = CfnAIWorkloadConfig.Builder.create(this, id).apply(initializer).build()
