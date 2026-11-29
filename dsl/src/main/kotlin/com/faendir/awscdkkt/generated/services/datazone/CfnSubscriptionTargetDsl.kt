package com.faendir.awscdkkt.generated.services.datazone

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.datazone.CfnSubscriptionTarget
import software.amazon.awscdk.services.datazone.CfnSubscriptionTargetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSubscriptionTarget(
  id: String,
  props: CfnSubscriptionTargetProps,
  initializer: @AwsCdkDsl CfnSubscriptionTarget.() -> Unit = {},
): CfnSubscriptionTarget = CfnSubscriptionTarget(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSubscriptionTarget(id: String, initializer: @AwsCdkDsl CfnSubscriptionTarget.Builder.() -> Unit = {}): CfnSubscriptionTarget = CfnSubscriptionTarget.Builder.create(this, id).apply(initializer).build()
