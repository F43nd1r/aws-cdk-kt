package com.faendir.awscdkkt.generated.services.billingconductor

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.billingconductor.CfnPricingPlan
import software.amazon.awscdk.services.billingconductor.CfnPricingPlanProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPricingPlan(
  id: String,
  props: CfnPricingPlanProps,
  initializer: @AwsCdkDsl CfnPricingPlan.() -> Unit = {},
): CfnPricingPlan = CfnPricingPlan(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPricingPlan(id: String, initializer: @AwsCdkDsl CfnPricingPlan.Builder.() -> Unit = {}): CfnPricingPlan = CfnPricingPlan.Builder.create(this, id).apply(initializer).build()
