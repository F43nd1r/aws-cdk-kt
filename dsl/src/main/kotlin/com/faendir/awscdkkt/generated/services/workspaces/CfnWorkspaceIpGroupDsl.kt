package com.faendir.awscdkkt.generated.services.workspaces

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.workspaces.CfnWorkspaceIpGroup
import software.amazon.awscdk.services.workspaces.CfnWorkspaceIpGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnWorkspaceIpGroup(
  id: String,
  props: CfnWorkspaceIpGroupProps,
  initializer: @AwsCdkDsl CfnWorkspaceIpGroup.() -> Unit = {},
): CfnWorkspaceIpGroup = CfnWorkspaceIpGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnWorkspaceIpGroup(id: String, initializer: @AwsCdkDsl CfnWorkspaceIpGroup.Builder.() -> Unit = {}): CfnWorkspaceIpGroup = CfnWorkspaceIpGroup.Builder.create(this, id).apply(initializer).build()
