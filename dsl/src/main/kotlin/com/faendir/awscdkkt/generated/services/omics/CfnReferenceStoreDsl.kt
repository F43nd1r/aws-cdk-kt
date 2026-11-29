package com.faendir.awscdkkt.generated.services.omics

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.omics.CfnReferenceStore
import software.amazon.awscdk.services.omics.CfnReferenceStoreProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnReferenceStore(
  id: String,
  props: CfnReferenceStoreProps,
  initializer: @AwsCdkDsl CfnReferenceStore.() -> Unit = {},
): CfnReferenceStore = CfnReferenceStore(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnReferenceStore(id: String, initializer: @AwsCdkDsl CfnReferenceStore.Builder.() -> Unit = {}): CfnReferenceStore = CfnReferenceStore.Builder.create(this, id).apply(initializer).build()
