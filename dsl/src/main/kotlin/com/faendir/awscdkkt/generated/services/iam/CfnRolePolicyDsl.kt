package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.CfnRolePolicy
import software.amazon.awscdk.services.iam.CfnRolePolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRolePolicy(
  id: String,
  props: CfnRolePolicyProps,
  initializer: @AwsCdkDsl CfnRolePolicy.() -> Unit = {},
): CfnRolePolicy = CfnRolePolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRolePolicy(id: String, initializer: @AwsCdkDsl CfnRolePolicy.Builder.() -> Unit = {}): CfnRolePolicy = CfnRolePolicy.Builder.create(this, id).apply(initializer).build()
