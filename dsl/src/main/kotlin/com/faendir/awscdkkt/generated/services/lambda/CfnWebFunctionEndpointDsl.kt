package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.CfnWebFunctionEndpoint
import software.amazon.awscdk.services.lambda.CfnWebFunctionEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnWebFunctionEndpoint(
  id: String,
  props: CfnWebFunctionEndpointProps,
  initializer: @AwsCdkDsl CfnWebFunctionEndpoint.() -> Unit = {},
): CfnWebFunctionEndpoint = CfnWebFunctionEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnWebFunctionEndpoint(id: String, initializer: @AwsCdkDsl CfnWebFunctionEndpoint.Builder.() -> Unit = {}): CfnWebFunctionEndpoint = CfnWebFunctionEndpoint.Builder.create(this, id).apply(initializer).build()
