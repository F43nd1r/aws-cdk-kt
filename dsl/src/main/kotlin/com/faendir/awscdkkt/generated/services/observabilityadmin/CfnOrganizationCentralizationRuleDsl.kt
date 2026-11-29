package com.faendir.awscdkkt.generated.services.observabilityadmin

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.observabilityadmin.CfnOrganizationCentralizationRule
import software.amazon.awscdk.services.observabilityadmin.CfnOrganizationCentralizationRuleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOrganizationCentralizationRule(
  id: String,
  props: CfnOrganizationCentralizationRuleProps,
  initializer: @AwsCdkDsl CfnOrganizationCentralizationRule.() -> Unit = {},
): CfnOrganizationCentralizationRule = CfnOrganizationCentralizationRule(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnOrganizationCentralizationRule(id: String, initializer: @AwsCdkDsl CfnOrganizationCentralizationRule.Builder.() -> Unit = {}): CfnOrganizationCentralizationRule = CfnOrganizationCentralizationRule.Builder.create(this, id).apply(initializer).build()
