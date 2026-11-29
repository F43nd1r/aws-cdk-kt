package com.faendir.awscdkkt.generated.services.route53resolver

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53resolver.CfnFirewallRuleGroupAssociation
import software.amazon.awscdk.services.route53resolver.CfnFirewallRuleGroupAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFirewallRuleGroupAssociation(
  id: String,
  props: CfnFirewallRuleGroupAssociationProps,
  initializer: @AwsCdkDsl CfnFirewallRuleGroupAssociation.() -> Unit = {},
): CfnFirewallRuleGroupAssociation = CfnFirewallRuleGroupAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFirewallRuleGroupAssociation(id: String, initializer: @AwsCdkDsl CfnFirewallRuleGroupAssociation.Builder.() -> Unit = {}): CfnFirewallRuleGroupAssociation = CfnFirewallRuleGroupAssociation.Builder.create(this, id).apply(initializer).build()
