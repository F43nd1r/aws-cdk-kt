package com.faendir.awscdkkt.generated.services.drs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.drs.CfnRecoveryPlan
import software.amazon.awscdk.services.drs.CfnRecoveryPlanProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRecoveryPlan(
  id: String,
  props: CfnRecoveryPlanProps,
  initializer: @AwsCdkDsl CfnRecoveryPlan.() -> Unit = {},
): CfnRecoveryPlan = CfnRecoveryPlan(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRecoveryPlan(id: String, initializer: @AwsCdkDsl CfnRecoveryPlan.Builder.() -> Unit = {}): CfnRecoveryPlan = CfnRecoveryPlan.Builder.create(this, id).apply(initializer).build()
