package com.faendir.awscdkkt.generated.services.s3vectors

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.s3vectors.CfnIndex
import software.amazon.awscdk.services.s3vectors.CfnIndexProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIndex(
  id: String,
  props: CfnIndexProps,
  initializer: @AwsCdkDsl CfnIndex.() -> Unit = {},
): CfnIndex = CfnIndex(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIndex(id: String, initializer: @AwsCdkDsl CfnIndex.Builder.() -> Unit = {}): CfnIndex = CfnIndex.Builder.create(this, id).apply(initializer).build()
