package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.LazyRole
import software.amazon.awscdk.services.iam.LazyRoleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.lazyRole(
  id: String,
  props: LazyRoleProps,
  initializer: @AwsCdkDsl LazyRole.() -> Unit = {},
): LazyRole = LazyRole(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildLazyRole(id: String, initializer: @AwsCdkDsl LazyRole.Builder.() -> Unit = {}): LazyRole = LazyRole.Builder.create(this, id).apply(initializer).build()
