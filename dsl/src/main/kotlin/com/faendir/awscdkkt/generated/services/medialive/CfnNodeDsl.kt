package com.faendir.awscdkkt.generated.services.medialive

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.medialive.CfnNode
import software.amazon.awscdk.services.medialive.CfnNodeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnNode(
  id: String,
  props: CfnNodeProps,
  initializer: @AwsCdkDsl CfnNode.() -> Unit = {},
): CfnNode = CfnNode(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnNode(id: String, initializer: @AwsCdkDsl CfnNode.Builder.() -> Unit = {}): CfnNode = CfnNode.Builder.create(this, id).apply(initializer).build()
