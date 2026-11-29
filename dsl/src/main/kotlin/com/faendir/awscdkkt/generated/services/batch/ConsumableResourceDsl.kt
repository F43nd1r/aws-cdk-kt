package com.faendir.awscdkkt.generated.services.batch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.batch.ConsumableResource
import software.amazon.awscdk.services.batch.ConsumableResourceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.consumableResource(
  id: String,
  props: ConsumableResourceProps,
  initializer: @AwsCdkDsl ConsumableResource.() -> Unit = {},
): ConsumableResource = ConsumableResource(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildConsumableResource(id: String, initializer: @AwsCdkDsl ConsumableResource.Builder.() -> Unit = {}): ConsumableResource = ConsumableResource.Builder.create(this, id).apply(initializer).build()
