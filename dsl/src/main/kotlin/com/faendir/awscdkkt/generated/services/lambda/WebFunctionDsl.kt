package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.WebFunction
import software.amazon.awscdk.services.lambda.WebFunctionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.webFunction(
  id: String,
  props: WebFunctionProps,
  initializer: @AwsCdkDsl WebFunction.() -> Unit = {},
): WebFunction = WebFunction(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildWebFunction(id: String, initializer: @AwsCdkDsl WebFunction.Builder.() -> Unit = {}): WebFunction = WebFunction.Builder.create(this, id).apply(initializer).build()
