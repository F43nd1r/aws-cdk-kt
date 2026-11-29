package com.faendir.awscdkkt.generated.services.apigatewayv2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigatewayv2.UsagePlan
import software.amazon.awscdk.services.apigatewayv2.UsagePlanProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.usagePlan(id: String, initializer: @AwsCdkDsl UsagePlan.() -> Unit = {}): UsagePlan = UsagePlan(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.usagePlan(
  id: String,
  props: UsagePlanProps,
  initializer: @AwsCdkDsl UsagePlan.() -> Unit = {},
): UsagePlan = UsagePlan(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildUsagePlan(id: String, initializer: @AwsCdkDsl UsagePlan.Builder.() -> Unit = {}): UsagePlan = UsagePlan.Builder.create(this, id).apply(initializer).build()
