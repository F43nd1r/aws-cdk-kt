package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.CfnUserPoolSessionConfigurationAttachment
import software.amazon.awscdk.services.cognito.CfnUserPoolSessionConfigurationAttachmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnUserPoolSessionConfigurationAttachment(
  id: String,
  props: CfnUserPoolSessionConfigurationAttachmentProps,
  initializer: @AwsCdkDsl CfnUserPoolSessionConfigurationAttachment.() -> Unit = {},
): CfnUserPoolSessionConfigurationAttachment = CfnUserPoolSessionConfigurationAttachment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnUserPoolSessionConfigurationAttachment(id: String, initializer: @AwsCdkDsl CfnUserPoolSessionConfigurationAttachment.Builder.() -> Unit = {}): CfnUserPoolSessionConfigurationAttachment = CfnUserPoolSessionConfigurationAttachment.Builder.create(this, id).apply(initializer).build()
