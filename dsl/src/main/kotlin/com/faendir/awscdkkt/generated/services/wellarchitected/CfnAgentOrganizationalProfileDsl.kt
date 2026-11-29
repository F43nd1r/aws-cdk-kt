package com.faendir.awscdkkt.generated.services.wellarchitected

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wellarchitected.CfnAgentOrganizationalProfile
import software.amazon.awscdk.services.wellarchitected.CfnAgentOrganizationalProfileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAgentOrganizationalProfile(
  id: String,
  props: CfnAgentOrganizationalProfileProps,
  initializer: @AwsCdkDsl CfnAgentOrganizationalProfile.() -> Unit = {},
): CfnAgentOrganizationalProfile = CfnAgentOrganizationalProfile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAgentOrganizationalProfile(id: String, initializer: @AwsCdkDsl CfnAgentOrganizationalProfile.Builder.() -> Unit = {}): CfnAgentOrganizationalProfile = CfnAgentOrganizationalProfile.Builder.create(this, id).apply(initializer).build()
