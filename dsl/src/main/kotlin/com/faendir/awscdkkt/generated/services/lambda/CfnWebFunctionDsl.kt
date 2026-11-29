package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.CfnWebFunction
import software.amazon.awscdk.services.lambda.CfnWebFunctionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnWebFunction(
  id: String,
  props: CfnWebFunctionProps,
  initializer: @AwsCdkDsl CfnWebFunction.() -> Unit = {},
): CfnWebFunction = CfnWebFunction(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnWebFunction(id: String, initializer: @AwsCdkDsl CfnWebFunction.Builder.() -> Unit = {}): CfnWebFunction = CfnWebFunction.Builder.create(this, id).apply(initializer).build()
