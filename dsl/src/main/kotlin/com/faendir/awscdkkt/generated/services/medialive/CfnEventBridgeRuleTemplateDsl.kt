package com.faendir.awscdkkt.generated.services.medialive

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.medialive.CfnEventBridgeRuleTemplate
import software.amazon.awscdk.services.medialive.CfnEventBridgeRuleTemplateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEventBridgeRuleTemplate(
  id: String,
  props: CfnEventBridgeRuleTemplateProps,
  initializer: @AwsCdkDsl CfnEventBridgeRuleTemplate.() -> Unit = {},
): CfnEventBridgeRuleTemplate = CfnEventBridgeRuleTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEventBridgeRuleTemplate(id: String, initializer: @AwsCdkDsl CfnEventBridgeRuleTemplate.Builder.() -> Unit = {}): CfnEventBridgeRuleTemplate = CfnEventBridgeRuleTemplate.Builder.create(this, id).apply(initializer).build()
