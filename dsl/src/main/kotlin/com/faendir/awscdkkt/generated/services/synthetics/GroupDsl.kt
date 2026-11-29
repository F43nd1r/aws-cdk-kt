package com.faendir.awscdkkt.generated.services.synthetics

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.synthetics.Group
import software.amazon.awscdk.services.synthetics.GroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.group(id: String, initializer: @AwsCdkDsl Group.() -> Unit = {}): Group = Group(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.group(
  id: String,
  props: GroupProps,
  initializer: @AwsCdkDsl Group.() -> Unit = {},
): Group = Group(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildGroup(id: String, initializer: @AwsCdkDsl Group.Builder.() -> Unit = {}): Group = Group.Builder.create(this, id).apply(initializer).build()
