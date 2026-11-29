package com.faendir.awscdkkt.generated.services.accessanalyzer

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.accessanalyzer.CfnArchiveRule
import software.amazon.awscdk.services.accessanalyzer.CfnArchiveRuleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnArchiveRule(
  id: String,
  props: CfnArchiveRuleProps,
  initializer: @AwsCdkDsl CfnArchiveRule.() -> Unit = {},
): CfnArchiveRule = CfnArchiveRule(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnArchiveRule(id: String, initializer: @AwsCdkDsl CfnArchiveRule.Builder.() -> Unit = {}): CfnArchiveRule = CfnArchiveRule.Builder.create(this, id).apply(initializer).build()
