package com.faendir.awscdkkt.generated.services.fsx

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.fsx.CfnFileCache
import software.amazon.awscdk.services.fsx.CfnFileCacheProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFileCache(
  id: String,
  props: CfnFileCacheProps,
  initializer: @AwsCdkDsl CfnFileCache.() -> Unit = {},
): CfnFileCache = CfnFileCache(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFileCache(id: String, initializer: @AwsCdkDsl CfnFileCache.Builder.() -> Unit = {}): CfnFileCache = CfnFileCache.Builder.create(this, id).apply(initializer).build()
