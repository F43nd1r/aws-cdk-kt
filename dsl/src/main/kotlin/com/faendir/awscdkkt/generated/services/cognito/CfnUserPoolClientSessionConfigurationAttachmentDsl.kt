package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.CfnUserPoolClientSessionConfigurationAttachment
import software.amazon.awscdk.services.cognito.CfnUserPoolClientSessionConfigurationAttachmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnUserPoolClientSessionConfigurationAttachment(
  id: String,
  props: CfnUserPoolClientSessionConfigurationAttachmentProps,
  initializer: @AwsCdkDsl CfnUserPoolClientSessionConfigurationAttachment.() -> Unit = {},
): CfnUserPoolClientSessionConfigurationAttachment = CfnUserPoolClientSessionConfigurationAttachment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnUserPoolClientSessionConfigurationAttachment(id: String, initializer: @AwsCdkDsl CfnUserPoolClientSessionConfigurationAttachment.Builder.() -> Unit = {}): CfnUserPoolClientSessionConfigurationAttachment = CfnUserPoolClientSessionConfigurationAttachment.Builder.create(this, id).apply(initializer).build()
