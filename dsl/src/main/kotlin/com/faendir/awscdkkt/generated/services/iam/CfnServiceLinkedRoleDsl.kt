package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.CfnServiceLinkedRole
import software.amazon.awscdk.services.iam.CfnServiceLinkedRoleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnServiceLinkedRole(id: String, initializer: @AwsCdkDsl CfnServiceLinkedRole.() -> Unit = {}): CfnServiceLinkedRole = CfnServiceLinkedRole(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnServiceLinkedRole(
  id: String,
  props: CfnServiceLinkedRoleProps,
  initializer: @AwsCdkDsl CfnServiceLinkedRole.() -> Unit = {},
): CfnServiceLinkedRole = CfnServiceLinkedRole(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnServiceLinkedRole(id: String, initializer: @AwsCdkDsl CfnServiceLinkedRole.Builder.() -> Unit = {}): CfnServiceLinkedRole = CfnServiceLinkedRole.Builder.create(this, id).apply(initializer).build()
