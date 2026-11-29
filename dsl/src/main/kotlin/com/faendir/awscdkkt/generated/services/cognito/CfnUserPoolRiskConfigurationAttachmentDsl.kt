package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.CfnUserPoolRiskConfigurationAttachment
import software.amazon.awscdk.services.cognito.CfnUserPoolRiskConfigurationAttachmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnUserPoolRiskConfigurationAttachment(
  id: String,
  props: CfnUserPoolRiskConfigurationAttachmentProps,
  initializer: @AwsCdkDsl CfnUserPoolRiskConfigurationAttachment.() -> Unit = {},
): CfnUserPoolRiskConfigurationAttachment = CfnUserPoolRiskConfigurationAttachment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnUserPoolRiskConfigurationAttachment(id: String, initializer: @AwsCdkDsl CfnUserPoolRiskConfigurationAttachment.Builder.() -> Unit = {}): CfnUserPoolRiskConfigurationAttachment = CfnUserPoolRiskConfigurationAttachment.Builder.create(this, id).apply(initializer).build()
