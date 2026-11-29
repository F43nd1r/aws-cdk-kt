package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.PolicyEngine
import software.amazon.awscdk.services.bedrockagentcore.PolicyEngineProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.policyEngine(id: String, initializer: @AwsCdkDsl PolicyEngine.() -> Unit = {}): PolicyEngine = PolicyEngine(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.policyEngine(
  id: String,
  props: PolicyEngineProps,
  initializer: @AwsCdkDsl PolicyEngine.() -> Unit = {},
): PolicyEngine = PolicyEngine(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildPolicyEngine(id: String, initializer: @AwsCdkDsl PolicyEngine.Builder.() -> Unit = {}): PolicyEngine = PolicyEngine.Builder.create(this, id).apply(initializer).build()
