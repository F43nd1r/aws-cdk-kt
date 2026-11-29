package com.faendir.awscdkkt.generated.services.batch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.batch.EcsJobDefinition
import software.amazon.awscdk.services.batch.EcsJobDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.ecsJobDefinition(
  id: String,
  props: EcsJobDefinitionProps,
  initializer: @AwsCdkDsl EcsJobDefinition.() -> Unit = {},
): EcsJobDefinition = EcsJobDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildEcsJobDefinition(id: String, initializer: @AwsCdkDsl EcsJobDefinition.Builder.() -> Unit = {}): EcsJobDefinition = EcsJobDefinition.Builder.create(this, id).apply(initializer).build()
