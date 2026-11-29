package com.faendir.awscdkkt.generated.services.omics

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.omics.CfnVariantStore
import software.amazon.awscdk.services.omics.CfnVariantStoreProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVariantStore(
  id: String,
  props: CfnVariantStoreProps,
  initializer: @AwsCdkDsl CfnVariantStore.() -> Unit = {},
): CfnVariantStore = CfnVariantStore(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVariantStore(id: String, initializer: @AwsCdkDsl CfnVariantStore.Builder.() -> Unit = {}): CfnVariantStore = CfnVariantStore.Builder.create(this, id).apply(initializer).build()
