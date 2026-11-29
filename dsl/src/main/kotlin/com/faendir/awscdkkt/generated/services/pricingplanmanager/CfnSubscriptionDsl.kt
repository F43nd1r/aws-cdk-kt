package com.faendir.awscdkkt.generated.services.pricingplanmanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pricingplanmanager.CfnSubscription
import software.amazon.awscdk.services.pricingplanmanager.CfnSubscriptionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSubscription(
  id: String,
  props: CfnSubscriptionProps,
  initializer: @AwsCdkDsl CfnSubscription.() -> Unit = {},
): CfnSubscription = CfnSubscription(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSubscription(id: String, initializer: @AwsCdkDsl CfnSubscription.Builder.() -> Unit = {}): CfnSubscription = CfnSubscription.Builder.create(this, id).apply(initializer).build()
