package com.faendir.awscdkkt.generated.services.wellarchitected

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wellarchitected.CfnAgentProfilePolicy
import software.amazon.awscdk.services.wellarchitected.CfnAgentProfilePolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAgentProfilePolicy(
  id: String,
  props: CfnAgentProfilePolicyProps,
  initializer: @AwsCdkDsl CfnAgentProfilePolicy.() -> Unit = {},
): CfnAgentProfilePolicy = CfnAgentProfilePolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAgentProfilePolicy(id: String, initializer: @AwsCdkDsl CfnAgentProfilePolicy.Builder.() -> Unit = {}): CfnAgentProfilePolicy = CfnAgentProfilePolicy.Builder.create(this, id).apply(initializer).build()
