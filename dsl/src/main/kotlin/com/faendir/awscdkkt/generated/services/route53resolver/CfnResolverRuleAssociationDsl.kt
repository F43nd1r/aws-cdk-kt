package com.faendir.awscdkkt.generated.services.route53resolver

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53resolver.CfnResolverRuleAssociation
import software.amazon.awscdk.services.route53resolver.CfnResolverRuleAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResolverRuleAssociation(
  id: String,
  props: CfnResolverRuleAssociationProps,
  initializer: @AwsCdkDsl CfnResolverRuleAssociation.() -> Unit = {},
): CfnResolverRuleAssociation = CfnResolverRuleAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnResolverRuleAssociation(id: String, initializer: @AwsCdkDsl CfnResolverRuleAssociation.Builder.() -> Unit = {}): CfnResolverRuleAssociation = CfnResolverRuleAssociation.Builder.create(this, id).apply(initializer).build()
