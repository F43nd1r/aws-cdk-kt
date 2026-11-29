package com.faendir.awscdkkt.generated.services.wellarchitected

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wellarchitected.CfnAgentGoal
import software.amazon.awscdk.services.wellarchitected.CfnAgentGoalProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAgentGoal(
  id: String,
  props: CfnAgentGoalProps,
  initializer: @AwsCdkDsl CfnAgentGoal.() -> Unit = {},
): CfnAgentGoal = CfnAgentGoal(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAgentGoal(id: String, initializer: @AwsCdkDsl CfnAgentGoal.Builder.() -> Unit = {}): CfnAgentGoal = CfnAgentGoal.Builder.create(this, id).apply(initializer).build()
