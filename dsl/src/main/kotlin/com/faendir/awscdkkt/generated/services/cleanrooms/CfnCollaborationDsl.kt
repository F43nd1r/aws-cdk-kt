package com.faendir.awscdkkt.generated.services.cleanrooms

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cleanrooms.CfnCollaboration
import software.amazon.awscdk.services.cleanrooms.CfnCollaborationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCollaboration(
  id: String,
  props: CfnCollaborationProps,
  initializer: @AwsCdkDsl CfnCollaboration.() -> Unit = {},
): CfnCollaboration = CfnCollaboration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCollaboration(id: String, initializer: @AwsCdkDsl CfnCollaboration.Builder.() -> Unit = {}): CfnCollaboration = CfnCollaboration.Builder.create(this, id).apply(initializer).build()
