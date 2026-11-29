package com.faendir.awscdkkt.generated.services.iot

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iot.CfnBillingGroup
import software.amazon.awscdk.services.iot.CfnBillingGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBillingGroup(id: String, initializer: @AwsCdkDsl CfnBillingGroup.() -> Unit = {}): CfnBillingGroup = CfnBillingGroup(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBillingGroup(
  id: String,
  props: CfnBillingGroupProps,
  initializer: @AwsCdkDsl CfnBillingGroup.() -> Unit = {},
): CfnBillingGroup = CfnBillingGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnBillingGroup(id: String, initializer: @AwsCdkDsl CfnBillingGroup.Builder.() -> Unit = {}): CfnBillingGroup = CfnBillingGroup.Builder.create(this, id).apply(initializer).build()
