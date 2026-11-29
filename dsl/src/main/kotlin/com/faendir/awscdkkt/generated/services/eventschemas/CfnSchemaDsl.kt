package com.faendir.awscdkkt.generated.services.eventschemas

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eventschemas.CfnSchema
import software.amazon.awscdk.services.eventschemas.CfnSchemaProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSchema(
  id: String,
  props: CfnSchemaProps,
  initializer: @AwsCdkDsl CfnSchema.() -> Unit = {},
): CfnSchema = CfnSchema(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSchema(id: String, initializer: @AwsCdkDsl CfnSchema.Builder.() -> Unit = {}): CfnSchema = CfnSchema.Builder.create(this, id).apply(initializer).build()
