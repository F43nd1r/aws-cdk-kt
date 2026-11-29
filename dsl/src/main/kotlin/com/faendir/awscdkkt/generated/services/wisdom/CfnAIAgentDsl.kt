package com.faendir.awscdkkt.generated.services.wisdom

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wisdom.CfnAIAgent
import software.amazon.awscdk.services.wisdom.CfnAIAgentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAIAgent(
  id: String,
  props: CfnAIAgentProps,
  initializer: @AwsCdkDsl CfnAIAgent.() -> Unit = {},
): CfnAIAgent = CfnAIAgent(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAIAgent(id: String, initializer: @AwsCdkDsl CfnAIAgent.Builder.() -> Unit = {}): CfnAIAgent = CfnAIAgent.Builder.create(this, id).apply(initializer).build()
