package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.AccessEntry
import software.amazon.awscdk.services.eks_v2.AccessEntryProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.accessEntry(
  id: String,
  props: AccessEntryProps,
  initializer: @AwsCdkDsl AccessEntry.() -> Unit = {},
): AccessEntry = AccessEntry(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildAccessEntry(id: String, initializer: @AwsCdkDsl AccessEntry.Builder.() -> Unit = {}): AccessEntry = AccessEntry.Builder.create(this, id).apply(initializer).build()
