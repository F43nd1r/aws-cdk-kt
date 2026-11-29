package com.faendir.awscdkkt.generated.services.networkmanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.networkmanager.CfnContextStore
import software.amazon.awscdk.services.networkmanager.CfnContextStoreProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnContextStore(id: String, initializer: @AwsCdkDsl CfnContextStore.() -> Unit = {}): CfnContextStore = CfnContextStore(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnContextStore(
  id: String,
  props: CfnContextStoreProps,
  initializer: @AwsCdkDsl CfnContextStore.() -> Unit = {},
): CfnContextStore = CfnContextStore(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnContextStore(id: String, initializer: @AwsCdkDsl CfnContextStore.Builder.() -> Unit = {}): CfnContextStore = CfnContextStore.Builder.create(this, id).apply(initializer).build()
