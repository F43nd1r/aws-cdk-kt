package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ecs.Ec2TaskDefinition
import software.amazon.awscdk.services.ecs.Ec2TaskDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.ec2TaskDefinition(id: String, initializer: @AwsCdkDsl Ec2TaskDefinition.() -> Unit = {}): Ec2TaskDefinition = Ec2TaskDefinition(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.ec2TaskDefinition(
  id: String,
  props: Ec2TaskDefinitionProps,
  initializer: @AwsCdkDsl Ec2TaskDefinition.() -> Unit = {},
): Ec2TaskDefinition = Ec2TaskDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildEc2TaskDefinition(id: String, initializer: @AwsCdkDsl Ec2TaskDefinition.Builder.() -> Unit = {}): Ec2TaskDefinition = Ec2TaskDefinition.Builder.create(this, id).apply(initializer).build()
