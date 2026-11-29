package com.faendir.awscdkkt.generated.services.s3

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.s3.Bucket
import software.amazon.awscdk.services.s3.BucketProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.bucket(id: String, initializer: @AwsCdkDsl Bucket.() -> Unit = {}): Bucket = Bucket(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.bucket(
  id: String,
  props: BucketProps,
  initializer: @AwsCdkDsl Bucket.() -> Unit = {},
): Bucket = Bucket(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildBucket(id: String, initializer: @AwsCdkDsl Bucket.Builder.() -> Unit = {}): Bucket = Bucket.Builder.create(this, id).apply(initializer).build()
