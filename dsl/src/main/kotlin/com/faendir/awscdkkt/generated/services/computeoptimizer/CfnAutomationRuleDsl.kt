package com.faendir.awscdkkt.generated.services.computeoptimizer

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.computeoptimizer.CfnAutomationRule
import software.amazon.awscdk.services.computeoptimizer.CfnAutomationRuleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAutomationRule(
  id: String,
  props: CfnAutomationRuleProps,
  initializer: @AwsCdkDsl CfnAutomationRule.() -> Unit = {},
): CfnAutomationRule = CfnAutomationRule(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAutomationRule(id: String, initializer: @AwsCdkDsl CfnAutomationRule.Builder.() -> Unit = {}): CfnAutomationRule = CfnAutomationRule.Builder.create(this, id).apply(initializer).build()
