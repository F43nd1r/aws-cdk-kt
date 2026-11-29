package com.faendir.awscdkkt.generated.services.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.logs.QueryDefinition
import software.amazon.awscdk.services.logs.QueryDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.queryDefinition(
  id: String,
  props: QueryDefinitionProps,
  initializer: @AwsCdkDsl QueryDefinition.() -> Unit = {},
): QueryDefinition = QueryDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildQueryDefinition(id: String, initializer: @AwsCdkDsl QueryDefinition.Builder.() -> Unit = {}): QueryDefinition = QueryDefinition.Builder.create(this, id).apply(initializer).build()
