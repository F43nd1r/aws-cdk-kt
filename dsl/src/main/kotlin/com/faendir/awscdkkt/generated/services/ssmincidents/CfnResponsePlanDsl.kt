package com.faendir.awscdkkt.generated.services.ssmincidents

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ssmincidents.CfnResponsePlan
import software.amazon.awscdk.services.ssmincidents.CfnResponsePlanProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResponsePlan(
  id: String,
  props: CfnResponsePlanProps,
  initializer: @AwsCdkDsl CfnResponsePlan.() -> Unit = {},
): CfnResponsePlan = CfnResponsePlan(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnResponsePlan(id: String, initializer: @AwsCdkDsl CfnResponsePlan.Builder.() -> Unit = {}): CfnResponsePlan = CfnResponsePlan.Builder.create(this, id).apply(initializer).build()
