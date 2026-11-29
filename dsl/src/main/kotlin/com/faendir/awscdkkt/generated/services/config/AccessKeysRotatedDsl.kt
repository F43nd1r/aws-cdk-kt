package com.faendir.awscdkkt.generated.services.config

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.config.AccessKeysRotated
import software.amazon.awscdk.services.config.AccessKeysRotatedProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.accessKeysRotated(id: String, initializer: @AwsCdkDsl AccessKeysRotated.() -> Unit = {}): AccessKeysRotated = AccessKeysRotated(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.accessKeysRotated(
  id: String,
  props: AccessKeysRotatedProps,
  initializer: @AwsCdkDsl AccessKeysRotated.() -> Unit = {},
): AccessKeysRotated = AccessKeysRotated(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildAccessKeysRotated(id: String, initializer: @AwsCdkDsl AccessKeysRotated.Builder.() -> Unit = {}): AccessKeysRotated = AccessKeysRotated.Builder.create(this, id).apply(initializer).build()
