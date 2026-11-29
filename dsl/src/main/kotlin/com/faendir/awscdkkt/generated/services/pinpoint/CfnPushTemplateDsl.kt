package com.faendir.awscdkkt.generated.services.pinpoint

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pinpoint.CfnPushTemplate
import software.amazon.awscdk.services.pinpoint.CfnPushTemplateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPushTemplate(
  id: String,
  props: CfnPushTemplateProps,
  initializer: @AwsCdkDsl CfnPushTemplate.() -> Unit = {},
): CfnPushTemplate = CfnPushTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPushTemplate(id: String, initializer: @AwsCdkDsl CfnPushTemplate.Builder.() -> Unit = {}): CfnPushTemplate = CfnPushTemplate.Builder.create(this, id).apply(initializer).build()
