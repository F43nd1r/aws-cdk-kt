package com.faendir.awscdkkt.generated.services.bcmpricingcalculator

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bcmpricingcalculator.CfnBillEstimate
import software.amazon.awscdk.services.bcmpricingcalculator.CfnBillEstimateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBillEstimate(
  id: String,
  props: CfnBillEstimateProps,
  initializer: @AwsCdkDsl CfnBillEstimate.() -> Unit = {},
): CfnBillEstimate = CfnBillEstimate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnBillEstimate(id: String, initializer: @AwsCdkDsl CfnBillEstimate.Builder.() -> Unit = {}): CfnBillEstimate = CfnBillEstimate.Builder.create(this, id).apply(initializer).build()
