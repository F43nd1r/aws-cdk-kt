package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.CfnUsagePlan
import software.amazon.awscdk.services.apigateway.CfnUsagePlanProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnUsagePlan(id: String, initializer: @AwsCdkDsl CfnUsagePlan.() -> Unit = {}): CfnUsagePlan = CfnUsagePlan(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnUsagePlan(
  id: String,
  props: CfnUsagePlanProps,
  initializer: @AwsCdkDsl CfnUsagePlan.() -> Unit = {},
): CfnUsagePlan = CfnUsagePlan(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnUsagePlan(id: String, initializer: @AwsCdkDsl CfnUsagePlan.Builder.() -> Unit = {}): CfnUsagePlan = CfnUsagePlan.Builder.create(this, id).apply(initializer).build()
