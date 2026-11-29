package com.faendir.awscdkkt.generated.services.route53resolver

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53resolver.CfnResolverRule
import software.amazon.awscdk.services.route53resolver.CfnResolverRuleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResolverRule(
  id: String,
  props: CfnResolverRuleProps,
  initializer: @AwsCdkDsl CfnResolverRule.() -> Unit = {},
): CfnResolverRule = CfnResolverRule(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnResolverRule(id: String, initializer: @AwsCdkDsl CfnResolverRule.Builder.() -> Unit = {}): CfnResolverRule = CfnResolverRule.Builder.create(this, id).apply(initializer).build()
