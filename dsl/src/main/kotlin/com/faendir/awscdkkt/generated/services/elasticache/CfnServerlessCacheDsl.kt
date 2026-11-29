package com.faendir.awscdkkt.generated.services.elasticache

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.elasticache.CfnServerlessCache
import software.amazon.awscdk.services.elasticache.CfnServerlessCacheProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnServerlessCache(
  id: String,
  props: CfnServerlessCacheProps,
  initializer: @AwsCdkDsl CfnServerlessCache.() -> Unit = {},
): CfnServerlessCache = CfnServerlessCache(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnServerlessCache(id: String, initializer: @AwsCdkDsl CfnServerlessCache.Builder.() -> Unit = {}): CfnServerlessCache = CfnServerlessCache.Builder.create(this, id).apply(initializer).build()
