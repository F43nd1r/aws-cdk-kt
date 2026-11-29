package com.faendir.awscdkkt.generated.services.iot

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iot.CfnThingPrincipalAttachment
import software.amazon.awscdk.services.iot.CfnThingPrincipalAttachmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnThingPrincipalAttachment(
  id: String,
  props: CfnThingPrincipalAttachmentProps,
  initializer: @AwsCdkDsl CfnThingPrincipalAttachment.() -> Unit = {},
): CfnThingPrincipalAttachment = CfnThingPrincipalAttachment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnThingPrincipalAttachment(id: String, initializer: @AwsCdkDsl CfnThingPrincipalAttachment.Builder.() -> Unit = {}): CfnThingPrincipalAttachment = CfnThingPrincipalAttachment.Builder.create(this, id).apply(initializer).build()
