package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnInsightRule
import software.amazon.awscdk.services.cloudwatch.CfnInsightRuleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInsightRule(
  id: String,
  props: CfnInsightRuleProps,
  initializer: @AwsCdkDsl CfnInsightRule.() -> Unit = {},
): CfnInsightRule = CfnInsightRule(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnInsightRule(id: String, initializer: @AwsCdkDsl CfnInsightRule.Builder.() -> Unit = {}): CfnInsightRule = CfnInsightRule.Builder.create(this, id).apply(initializer).build()
