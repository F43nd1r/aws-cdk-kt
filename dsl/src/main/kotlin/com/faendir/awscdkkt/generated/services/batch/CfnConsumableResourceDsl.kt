package com.faendir.awscdkkt.generated.services.batch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.batch.CfnConsumableResource
import software.amazon.awscdk.services.batch.CfnConsumableResourceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnConsumableResource(
  id: String,
  props: CfnConsumableResourceProps,
  initializer: @AwsCdkDsl CfnConsumableResource.() -> Unit = {},
): CfnConsumableResource = CfnConsumableResource(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnConsumableResource(id: String, initializer: @AwsCdkDsl CfnConsumableResource.Builder.() -> Unit = {}): CfnConsumableResource = CfnConsumableResource.Builder.create(this, id).apply(initializer).build()
