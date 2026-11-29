package com.faendir.awscdkkt.generated.services.batch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.batch.CfnSchedulingPolicy
import software.amazon.awscdk.services.batch.CfnSchedulingPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSchedulingPolicy(id: String, initializer: @AwsCdkDsl CfnSchedulingPolicy.() -> Unit = {}): CfnSchedulingPolicy = CfnSchedulingPolicy(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSchedulingPolicy(
  id: String,
  props: CfnSchedulingPolicyProps,
  initializer: @AwsCdkDsl CfnSchedulingPolicy.() -> Unit = {},
): CfnSchedulingPolicy = CfnSchedulingPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSchedulingPolicy(id: String, initializer: @AwsCdkDsl CfnSchedulingPolicy.Builder.() -> Unit = {}): CfnSchedulingPolicy = CfnSchedulingPolicy.Builder.create(this, id).apply(initializer).build()
