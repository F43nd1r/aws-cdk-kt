package com.faendir.awscdkkt.generated.services.wellarchitected

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wellarchitected.CfnAgentProfile
import software.amazon.awscdk.services.wellarchitected.CfnAgentProfileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAgentProfile(
  id: String,
  props: CfnAgentProfileProps,
  initializer: @AwsCdkDsl CfnAgentProfile.() -> Unit = {},
): CfnAgentProfile = CfnAgentProfile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAgentProfile(id: String, initializer: @AwsCdkDsl CfnAgentProfile.Builder.() -> Unit = {}): CfnAgentProfile = CfnAgentProfile.Builder.create(this, id).apply(initializer).build()
