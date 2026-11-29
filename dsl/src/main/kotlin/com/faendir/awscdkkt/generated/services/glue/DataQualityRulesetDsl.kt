package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.DataQualityRuleset
import software.amazon.awscdk.services.glue.DataQualityRulesetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.dataQualityRuleset(
  id: String,
  props: DataQualityRulesetProps,
  initializer: @AwsCdkDsl DataQualityRuleset.() -> Unit = {},
): DataQualityRuleset = DataQualityRuleset(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildDataQualityRuleset(id: String, initializer: @AwsCdkDsl DataQualityRuleset.Builder.() -> Unit = {}): DataQualityRuleset = DataQualityRuleset.Builder.create(this, id).apply(initializer).build()
