package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnModelExplainabilityJobDefinition
import software.amazon.awscdk.services.sagemaker.CfnModelExplainabilityJobDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnModelExplainabilityJobDefinition(
  id: String,
  props: CfnModelExplainabilityJobDefinitionProps,
  initializer: @AwsCdkDsl CfnModelExplainabilityJobDefinition.() -> Unit = {},
): CfnModelExplainabilityJobDefinition = CfnModelExplainabilityJobDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnModelExplainabilityJobDefinition(id: String, initializer: @AwsCdkDsl CfnModelExplainabilityJobDefinition.Builder.() -> Unit = {}): CfnModelExplainabilityJobDefinition = CfnModelExplainabilityJobDefinition.Builder.create(this, id).apply(initializer).build()
