package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ecs.ManagedInstancesCapacityProvider
import software.amazon.awscdk.services.ecs.ManagedInstancesCapacityProviderProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.managedInstancesCapacityProvider(
  id: String,
  props: ManagedInstancesCapacityProviderProps,
  initializer: @AwsCdkDsl ManagedInstancesCapacityProvider.() -> Unit = {},
): ManagedInstancesCapacityProvider = ManagedInstancesCapacityProvider(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildManagedInstancesCapacityProvider(id: String, initializer: @AwsCdkDsl ManagedInstancesCapacityProvider.Builder.() -> Unit = {}): ManagedInstancesCapacityProvider = ManagedInstancesCapacityProvider.Builder.create(this, id).apply(initializer).build()
