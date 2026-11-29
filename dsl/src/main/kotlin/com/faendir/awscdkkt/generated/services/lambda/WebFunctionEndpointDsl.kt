package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.WebFunctionEndpoint
import software.amazon.awscdk.services.lambda.WebFunctionEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.webFunctionEndpoint(
  id: String,
  props: WebFunctionEndpointProps,
  initializer: @AwsCdkDsl WebFunctionEndpoint.() -> Unit = {},
): WebFunctionEndpoint = WebFunctionEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildWebFunctionEndpoint(id: String, initializer: @AwsCdkDsl WebFunctionEndpoint.Builder.() -> Unit = {}): WebFunctionEndpoint = WebFunctionEndpoint.Builder.create(this, id).apply(initializer).build()
