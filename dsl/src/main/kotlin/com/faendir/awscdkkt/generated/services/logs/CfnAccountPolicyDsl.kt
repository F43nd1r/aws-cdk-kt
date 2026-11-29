package com.faendir.awscdkkt.generated.services.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.logs.CfnAccountPolicy
import software.amazon.awscdk.services.logs.CfnAccountPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAccountPolicy(
  id: String,
  props: CfnAccountPolicyProps,
  initializer: @AwsCdkDsl CfnAccountPolicy.() -> Unit = {},
): CfnAccountPolicy = CfnAccountPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAccountPolicy(id: String, initializer: @AwsCdkDsl CfnAccountPolicy.Builder.() -> Unit = {}): CfnAccountPolicy = CfnAccountPolicy.Builder.create(this, id).apply(initializer).build()
