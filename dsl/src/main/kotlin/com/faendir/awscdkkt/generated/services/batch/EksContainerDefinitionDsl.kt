package com.faendir.awscdkkt.generated.services.batch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.batch.EksContainerDefinition
import software.amazon.awscdk.services.batch.EksContainerDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.eksContainerDefinition(
  id: String,
  props: EksContainerDefinitionProps,
  initializer: @AwsCdkDsl EksContainerDefinition.() -> Unit = {},
): EksContainerDefinition = EksContainerDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildEksContainerDefinition(id: String, initializer: @AwsCdkDsl EksContainerDefinition.Builder.() -> Unit = {}): EksContainerDefinition = EksContainerDefinition.Builder.create(this, id).apply(initializer).build()
