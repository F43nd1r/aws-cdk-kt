package com.faendir.awscdkkt.generated.services.wellarchitected

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wellarchitected.CfnAgentContext
import software.amazon.awscdk.services.wellarchitected.CfnAgentContextProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAgentContext(
  id: String,
  props: CfnAgentContextProps,
  initializer: @AwsCdkDsl CfnAgentContext.() -> Unit = {},
): CfnAgentContext = CfnAgentContext(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAgentContext(id: String, initializer: @AwsCdkDsl CfnAgentContext.Builder.() -> Unit = {}): CfnAgentContext = CfnAgentContext.Builder.create(this, id).apply(initializer).build()
