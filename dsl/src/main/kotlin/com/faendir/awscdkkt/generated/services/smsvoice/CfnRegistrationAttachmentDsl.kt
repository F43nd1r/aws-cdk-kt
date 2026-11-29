package com.faendir.awscdkkt.generated.services.smsvoice

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.smsvoice.CfnRegistrationAttachment
import software.amazon.awscdk.services.smsvoice.CfnRegistrationAttachmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRegistrationAttachment(id: String, initializer: @AwsCdkDsl CfnRegistrationAttachment.() -> Unit = {}): CfnRegistrationAttachment = CfnRegistrationAttachment(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRegistrationAttachment(
  id: String,
  props: CfnRegistrationAttachmentProps,
  initializer: @AwsCdkDsl CfnRegistrationAttachment.() -> Unit = {},
): CfnRegistrationAttachment = CfnRegistrationAttachment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRegistrationAttachment(id: String, initializer: @AwsCdkDsl CfnRegistrationAttachment.Builder.() -> Unit = {}): CfnRegistrationAttachment = CfnRegistrationAttachment.Builder.create(this, id).apply(initializer).build()
