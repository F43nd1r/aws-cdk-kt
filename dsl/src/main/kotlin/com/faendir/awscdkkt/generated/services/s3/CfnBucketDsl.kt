package com.faendir.awscdkkt.generated.services.s3

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.s3.CfnBucket
import software.amazon.awscdk.services.s3.CfnBucketProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBucket(id: String, initializer: @AwsCdkDsl CfnBucket.() -> Unit = {}): CfnBucket = CfnBucket(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBucket(
  id: String,
  props: CfnBucketProps,
  initializer: @AwsCdkDsl CfnBucket.() -> Unit = {},
): CfnBucket = CfnBucket(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnBucket(id: String, initializer: @AwsCdkDsl CfnBucket.Builder.() -> Unit = {}): CfnBucket = CfnBucket.Builder.create(this, id).apply(initializer).build()
