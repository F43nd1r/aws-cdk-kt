package com.faendir.awscdkkt.generated.services.entityresolution

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.entityresolution.CfnSchemaMapping
import software.amazon.awscdk.services.entityresolution.CfnSchemaMappingProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSchemaMapping(
  id: String,
  props: CfnSchemaMappingProps,
  initializer: @AwsCdkDsl CfnSchemaMapping.() -> Unit = {},
): CfnSchemaMapping = CfnSchemaMapping(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSchemaMapping(id: String, initializer: @AwsCdkDsl CfnSchemaMapping.Builder.() -> Unit = {}): CfnSchemaMapping = CfnSchemaMapping.Builder.create(this, id).apply(initializer).build()
