package com.faendir.awscdkkt.generated.services.securityagent

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.securityagent.CfnAgentSpace
import software.amazon.awscdk.services.securityagent.CfnAgentSpaceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAgentSpace(
  id: String,
  props: CfnAgentSpaceProps,
  initializer: @AwsCdkDsl CfnAgentSpace.() -> Unit = {},
): CfnAgentSpace = CfnAgentSpace(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAgentSpace(id: String, initializer: @AwsCdkDsl CfnAgentSpace.Builder.() -> Unit = {}): CfnAgentSpace = CfnAgentSpace.Builder.create(this, id).apply(initializer).build()
