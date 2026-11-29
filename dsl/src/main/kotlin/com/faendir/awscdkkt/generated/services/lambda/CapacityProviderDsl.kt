package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.CapacityProvider
import software.amazon.awscdk.services.lambda.CapacityProviderProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.capacityProvider(
  id: String,
  props: CapacityProviderProps,
  initializer: @AwsCdkDsl CapacityProvider.() -> Unit = {},
): CapacityProvider = CapacityProvider(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCapacityProvider(id: String, initializer: @AwsCdkDsl CapacityProvider.Builder.() -> Unit = {}): CapacityProvider = CapacityProvider.Builder.create(this, id).apply(initializer).build()
