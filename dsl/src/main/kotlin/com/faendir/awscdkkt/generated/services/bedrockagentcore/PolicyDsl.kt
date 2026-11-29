package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.Policy
import software.amazon.awscdk.services.bedrockagentcore.PolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.policy(
  id: String,
  props: PolicyProps,
  initializer: @AwsCdkDsl Policy.() -> Unit = {},
): Policy = Policy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildPolicy(id: String, initializer: @AwsCdkDsl Policy.Builder.() -> Unit = {}): Policy = Policy.Builder.create(this, id).apply(initializer).build()
