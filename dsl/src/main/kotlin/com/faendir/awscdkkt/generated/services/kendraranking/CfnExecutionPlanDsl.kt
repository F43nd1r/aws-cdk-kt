package com.faendir.awscdkkt.generated.services.kendraranking

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.kendraranking.CfnExecutionPlan
import software.amazon.awscdk.services.kendraranking.CfnExecutionPlanProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnExecutionPlan(
  id: String,
  props: CfnExecutionPlanProps,
  initializer: @AwsCdkDsl CfnExecutionPlan.() -> Unit = {},
): CfnExecutionPlan = CfnExecutionPlan(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnExecutionPlan(id: String, initializer: @AwsCdkDsl CfnExecutionPlan.Builder.() -> Unit = {}): CfnExecutionPlan = CfnExecutionPlan.Builder.create(this, id).apply(initializer).build()
