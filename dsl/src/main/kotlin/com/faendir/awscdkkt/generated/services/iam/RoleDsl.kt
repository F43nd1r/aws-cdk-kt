package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.Role
import software.amazon.awscdk.services.iam.RoleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.role(
  id: String,
  props: RoleProps,
  initializer: @AwsCdkDsl Role.() -> Unit = {},
): Role = Role(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildRole(id: String, initializer: @AwsCdkDsl Role.Builder.() -> Unit = {}): Role = Role.Builder.create(this, id).apply(initializer).build()
