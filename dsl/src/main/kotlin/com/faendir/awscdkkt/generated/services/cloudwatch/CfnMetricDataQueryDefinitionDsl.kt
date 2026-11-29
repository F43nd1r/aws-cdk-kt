package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnMetricDataQueryDefinition
import software.amazon.awscdk.services.cloudwatch.CfnMetricDataQueryDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnMetricDataQueryDefinition(
  id: String,
  props: CfnMetricDataQueryDefinitionProps,
  initializer: @AwsCdkDsl CfnMetricDataQueryDefinition.() -> Unit = {},
): CfnMetricDataQueryDefinition = CfnMetricDataQueryDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnMetricDataQueryDefinition(id: String, initializer: @AwsCdkDsl CfnMetricDataQueryDefinition.Builder.() -> Unit = {}): CfnMetricDataQueryDefinition = CfnMetricDataQueryDefinition.Builder.create(this, id).apply(initializer).build()
