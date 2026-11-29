package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ecs.ContainerDefinition
import software.amazon.awscdk.services.ecs.ContainerDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.containerDefinition(
  id: String,
  props: ContainerDefinitionProps,
  initializer: @AwsCdkDsl ContainerDefinition.() -> Unit = {},
): ContainerDefinition = ContainerDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildContainerDefinition(id: String, initializer: @AwsCdkDsl ContainerDefinition.Builder.() -> Unit = {}): ContainerDefinition = ContainerDefinition.Builder.create(this, id).apply(initializer).build()
