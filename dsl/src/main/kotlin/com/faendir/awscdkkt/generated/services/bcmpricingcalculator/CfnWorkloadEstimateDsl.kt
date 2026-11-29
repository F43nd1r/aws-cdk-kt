package com.faendir.awscdkkt.generated.services.bcmpricingcalculator

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bcmpricingcalculator.CfnWorkloadEstimate
import software.amazon.awscdk.services.bcmpricingcalculator.CfnWorkloadEstimateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnWorkloadEstimate(
  id: String,
  props: CfnWorkloadEstimateProps,
  initializer: @AwsCdkDsl CfnWorkloadEstimate.() -> Unit = {},
): CfnWorkloadEstimate = CfnWorkloadEstimate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnWorkloadEstimate(id: String, initializer: @AwsCdkDsl CfnWorkloadEstimate.Builder.() -> Unit = {}): CfnWorkloadEstimate = CfnWorkloadEstimate.Builder.create(this, id).apply(initializer).build()
