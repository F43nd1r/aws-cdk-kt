package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.KeyValueStore
import software.amazon.awscdk.services.cloudfront.KeyValueStoreProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.keyValueStore(id: String, initializer: @AwsCdkDsl KeyValueStore.() -> Unit = {}): KeyValueStore = KeyValueStore(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.keyValueStore(
  id: String,
  props: KeyValueStoreProps,
  initializer: @AwsCdkDsl KeyValueStore.() -> Unit = {},
): KeyValueStore = KeyValueStore(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildKeyValueStore(id: String, initializer: @AwsCdkDsl KeyValueStore.Builder.() -> Unit = {}): KeyValueStore = KeyValueStore.Builder.create(this, id).apply(initializer).build()
