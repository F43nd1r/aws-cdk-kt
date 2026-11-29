package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnExperiment
import software.amazon.awscdk.services.sagemaker.CfnExperimentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnExperiment(
  id: String,
  props: CfnExperimentProps,
  initializer: @AwsCdkDsl CfnExperiment.() -> Unit = {},
): CfnExperiment = CfnExperiment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnExperiment(id: String, initializer: @AwsCdkDsl CfnExperiment.Builder.() -> Unit = {}): CfnExperiment = CfnExperiment.Builder.create(this, id).apply(initializer).build()
