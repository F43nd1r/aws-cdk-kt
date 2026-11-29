package com.faendir.awscdkkt.generated.services.batch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.batch.CfnJobDefinition
import software.amazon.awscdk.services.batch.CfnJobDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnJobDefinition(
  id: String,
  props: CfnJobDefinitionProps,
  initializer: @AwsCdkDsl CfnJobDefinition.() -> Unit = {},
): CfnJobDefinition = CfnJobDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnJobDefinition(id: String, initializer: @AwsCdkDsl CfnJobDefinition.Builder.() -> Unit = {}): CfnJobDefinition = CfnJobDefinition.Builder.create(this, id).apply(initializer).build()
