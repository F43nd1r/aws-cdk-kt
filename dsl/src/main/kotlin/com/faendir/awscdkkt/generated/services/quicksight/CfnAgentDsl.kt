package com.faendir.awscdkkt.generated.services.quicksight

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.quicksight.CfnAgent
import software.amazon.awscdk.services.quicksight.CfnAgentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAgent(
  id: String,
  props: CfnAgentProps,
  initializer: @AwsCdkDsl CfnAgent.() -> Unit = {},
): CfnAgent = CfnAgent(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAgent(id: String, initializer: @AwsCdkDsl CfnAgent.Builder.() -> Unit = {}): CfnAgent = CfnAgent.Builder.create(this, id).apply(initializer).build()
