package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.CachePolicy
import software.amazon.awscdk.services.cloudfront.CachePolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cachePolicy(id: String, initializer: @AwsCdkDsl CachePolicy.() -> Unit = {}): CachePolicy = CachePolicy(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cachePolicy(
  id: String,
  props: CachePolicyProps,
  initializer: @AwsCdkDsl CachePolicy.() -> Unit = {},
): CachePolicy = CachePolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCachePolicy(id: String, initializer: @AwsCdkDsl CachePolicy.Builder.() -> Unit = {}): CachePolicy = CachePolicy.Builder.create(this, id).apply(initializer).build()
