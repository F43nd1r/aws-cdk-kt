package com.faendir.awscdkkt.generated.services.route53recoverycontrol

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53recoverycontrol.CfnSafetyRule
import software.amazon.awscdk.services.route53recoverycontrol.CfnSafetyRuleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSafetyRule(
  id: String,
  props: CfnSafetyRuleProps,
  initializer: @AwsCdkDsl CfnSafetyRule.() -> Unit = {},
): CfnSafetyRule = CfnSafetyRule(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSafetyRule(id: String, initializer: @AwsCdkDsl CfnSafetyRule.Builder.() -> Unit = {}): CfnSafetyRule = CfnSafetyRule.Builder.create(this, id).apply(initializer).build()
