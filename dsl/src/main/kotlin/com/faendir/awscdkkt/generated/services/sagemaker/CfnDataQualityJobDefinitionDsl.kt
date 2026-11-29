package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnDataQualityJobDefinition
import software.amazon.awscdk.services.sagemaker.CfnDataQualityJobDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDataQualityJobDefinition(
  id: String,
  props: CfnDataQualityJobDefinitionProps,
  initializer: @AwsCdkDsl CfnDataQualityJobDefinition.() -> Unit = {},
): CfnDataQualityJobDefinition = CfnDataQualityJobDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDataQualityJobDefinition(id: String, initializer: @AwsCdkDsl CfnDataQualityJobDefinition.Builder.() -> Unit = {}): CfnDataQualityJobDefinition = CfnDataQualityJobDefinition.Builder.create(this, id).apply(initializer).build()
