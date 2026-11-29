package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ecs.CfnTaskDefinition
import software.amazon.awscdk.services.ecs.CfnTaskDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTaskDefinition(id: String, initializer: @AwsCdkDsl CfnTaskDefinition.() -> Unit = {}): CfnTaskDefinition = CfnTaskDefinition(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTaskDefinition(
  id: String,
  props: CfnTaskDefinitionProps,
  initializer: @AwsCdkDsl CfnTaskDefinition.() -> Unit = {},
): CfnTaskDefinition = CfnTaskDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTaskDefinition(id: String, initializer: @AwsCdkDsl CfnTaskDefinition.Builder.() -> Unit = {}): CfnTaskDefinition = CfnTaskDefinition.Builder.create(this, id).apply(initializer).build()
