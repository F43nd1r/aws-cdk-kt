package com.faendir.awscdkkt.generated.services.bedrock

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrock.CfnAgentAlias
import software.amazon.awscdk.services.bedrock.CfnAgentAliasProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAgentAlias(
  id: String,
  props: CfnAgentAliasProps,
  initializer: @AwsCdkDsl CfnAgentAlias.() -> Unit = {},
): CfnAgentAlias = CfnAgentAlias(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAgentAlias(id: String, initializer: @AwsCdkDsl CfnAgentAlias.Builder.() -> Unit = {}): CfnAgentAlias = CfnAgentAlias.Builder.create(this, id).apply(initializer).build()
