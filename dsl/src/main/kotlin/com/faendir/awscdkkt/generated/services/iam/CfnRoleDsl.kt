package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.CfnRole
import software.amazon.awscdk.services.iam.CfnRoleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRole(
  id: String,
  props: CfnRoleProps,
  initializer: @AwsCdkDsl CfnRole.() -> Unit = {},
): CfnRole = CfnRole(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRole(id: String, initializer: @AwsCdkDsl CfnRole.Builder.() -> Unit = {}): CfnRole = CfnRole.Builder.create(this, id).apply(initializer).build()
