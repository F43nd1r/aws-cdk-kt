package com.faendir.awscdkkt.generated.services.pinpoint

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pinpoint.CfnSmsTemplate
import software.amazon.awscdk.services.pinpoint.CfnSmsTemplateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSmsTemplate(
  id: String,
  props: CfnSmsTemplateProps,
  initializer: @AwsCdkDsl CfnSmsTemplate.() -> Unit = {},
): CfnSmsTemplate = CfnSmsTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSmsTemplate(id: String, initializer: @AwsCdkDsl CfnSmsTemplate.Builder.() -> Unit = {}): CfnSmsTemplate = CfnSmsTemplate.Builder.create(this, id).apply(initializer).build()
