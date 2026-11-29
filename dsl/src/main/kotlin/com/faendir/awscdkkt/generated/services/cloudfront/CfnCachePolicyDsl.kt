package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.CfnCachePolicy
import software.amazon.awscdk.services.cloudfront.CfnCachePolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCachePolicy(
  id: String,
  props: CfnCachePolicyProps,
  initializer: @AwsCdkDsl CfnCachePolicy.() -> Unit = {},
): CfnCachePolicy = CfnCachePolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCachePolicy(id: String, initializer: @AwsCdkDsl CfnCachePolicy.Builder.() -> Unit = {}): CfnCachePolicy = CfnCachePolicy.Builder.create(this, id).apply(initializer).build()
