package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.RuntimeEndpoint
import software.amazon.awscdk.services.bedrockagentcore.RuntimeEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.runtimeEndpoint(
  id: String,
  props: RuntimeEndpointProps,
  initializer: @AwsCdkDsl RuntimeEndpoint.() -> Unit = {},
): RuntimeEndpoint = RuntimeEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildRuntimeEndpoint(id: String, initializer: @AwsCdkDsl RuntimeEndpoint.Builder.() -> Unit = {}): RuntimeEndpoint = RuntimeEndpoint.Builder.create(this, id).apply(initializer).build()
