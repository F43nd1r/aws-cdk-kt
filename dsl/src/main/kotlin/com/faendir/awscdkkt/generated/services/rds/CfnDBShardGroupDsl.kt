package com.faendir.awscdkkt.generated.services.rds

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.rds.CfnDBShardGroup
import software.amazon.awscdk.services.rds.CfnDBShardGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDBShardGroup(
  id: String,
  props: CfnDBShardGroupProps,
  initializer: @AwsCdkDsl CfnDBShardGroup.() -> Unit = {},
): CfnDBShardGroup = CfnDBShardGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDBShardGroup(id: String, initializer: @AwsCdkDsl CfnDBShardGroup.Builder.() -> Unit = {}): CfnDBShardGroup = CfnDBShardGroup.Builder.create(this, id).apply(initializer).build()
