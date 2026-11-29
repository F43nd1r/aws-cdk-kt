package com.faendir.awscdkkt.generated.services.customerprofiles

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.customerprofiles.CfnRecommenderSchema
import software.amazon.awscdk.services.customerprofiles.CfnRecommenderSchemaProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRecommenderSchema(
  id: String,
  props: CfnRecommenderSchemaProps,
  initializer: @AwsCdkDsl CfnRecommenderSchema.() -> Unit = {},
): CfnRecommenderSchema = CfnRecommenderSchema(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRecommenderSchema(id: String, initializer: @AwsCdkDsl CfnRecommenderSchema.Builder.() -> Unit = {}): CfnRecommenderSchema = CfnRecommenderSchema.Builder.create(this, id).apply(initializer).build()
