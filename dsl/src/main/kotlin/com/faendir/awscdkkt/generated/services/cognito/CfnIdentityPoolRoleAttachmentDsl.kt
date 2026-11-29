package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.CfnIdentityPoolRoleAttachment
import software.amazon.awscdk.services.cognito.CfnIdentityPoolRoleAttachmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIdentityPoolRoleAttachment(
  id: String,
  props: CfnIdentityPoolRoleAttachmentProps,
  initializer: @AwsCdkDsl CfnIdentityPoolRoleAttachment.() -> Unit = {},
): CfnIdentityPoolRoleAttachment = CfnIdentityPoolRoleAttachment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIdentityPoolRoleAttachment(id: String, initializer: @AwsCdkDsl CfnIdentityPoolRoleAttachment.Builder.() -> Unit = {}): CfnIdentityPoolRoleAttachment = CfnIdentityPoolRoleAttachment.Builder.create(this, id).apply(initializer).build()
