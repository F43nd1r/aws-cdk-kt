package com.faendir.awscdkkt.generated.services.route53resolver

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53resolver.CfnFirewallRuleGroup
import software.amazon.awscdk.services.route53resolver.CfnFirewallRuleGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFirewallRuleGroup(id: String, initializer: @AwsCdkDsl CfnFirewallRuleGroup.() -> Unit = {}): CfnFirewallRuleGroup = CfnFirewallRuleGroup(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFirewallRuleGroup(
  id: String,
  props: CfnFirewallRuleGroupProps,
  initializer: @AwsCdkDsl CfnFirewallRuleGroup.() -> Unit = {},
): CfnFirewallRuleGroup = CfnFirewallRuleGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFirewallRuleGroup(id: String, initializer: @AwsCdkDsl CfnFirewallRuleGroup.Builder.() -> Unit = {}): CfnFirewallRuleGroup = CfnFirewallRuleGroup.Builder.create(this, id).apply(initializer).build()
