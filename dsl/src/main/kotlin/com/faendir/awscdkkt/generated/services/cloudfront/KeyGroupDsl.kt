package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.KeyGroup
import software.amazon.awscdk.services.cloudfront.KeyGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.keyGroup(
  id: String,
  props: KeyGroupProps,
  initializer: @AwsCdkDsl KeyGroup.() -> Unit = {},
): KeyGroup = KeyGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildKeyGroup(id: String, initializer: @AwsCdkDsl KeyGroup.Builder.() -> Unit = {}): KeyGroup = KeyGroup.Builder.create(this, id).apply(initializer).build()
