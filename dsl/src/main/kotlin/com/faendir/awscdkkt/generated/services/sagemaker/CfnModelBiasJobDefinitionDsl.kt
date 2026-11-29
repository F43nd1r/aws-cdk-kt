package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnModelBiasJobDefinition
import software.amazon.awscdk.services.sagemaker.CfnModelBiasJobDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnModelBiasJobDefinition(
  id: String,
  props: CfnModelBiasJobDefinitionProps,
  initializer: @AwsCdkDsl CfnModelBiasJobDefinition.() -> Unit = {},
): CfnModelBiasJobDefinition = CfnModelBiasJobDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnModelBiasJobDefinition(id: String, initializer: @AwsCdkDsl CfnModelBiasJobDefinition.Builder.() -> Unit = {}): CfnModelBiasJobDefinition = CfnModelBiasJobDefinition.Builder.create(this, id).apply(initializer).build()
