package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.CfnUserPolicy
import software.amazon.awscdk.services.iam.CfnUserPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnUserPolicy(
  id: String,
  props: CfnUserPolicyProps,
  initializer: @AwsCdkDsl CfnUserPolicy.() -> Unit = {},
): CfnUserPolicy = CfnUserPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnUserPolicy(id: String, initializer: @AwsCdkDsl CfnUserPolicy.Builder.() -> Unit = {}): CfnUserPolicy = CfnUserPolicy.Builder.create(this, id).apply(initializer).build()
