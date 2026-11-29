package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.CfnKeyValueStore
import software.amazon.awscdk.services.cloudfront.CfnKeyValueStoreProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnKeyValueStore(
  id: String,
  props: CfnKeyValueStoreProps,
  initializer: @AwsCdkDsl CfnKeyValueStore.() -> Unit = {},
): CfnKeyValueStore = CfnKeyValueStore(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnKeyValueStore(id: String, initializer: @AwsCdkDsl CfnKeyValueStore.Builder.() -> Unit = {}): CfnKeyValueStore = CfnKeyValueStore.Builder.create(this, id).apply(initializer).build()
