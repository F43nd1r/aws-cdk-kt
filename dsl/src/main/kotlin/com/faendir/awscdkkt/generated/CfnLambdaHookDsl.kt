package com.faendir.awscdkkt.generated

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.CfnLambdaHook
import software.amazon.awscdk.CfnLambdaHookProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLambdaHook(
  id: String,
  props: CfnLambdaHookProps,
  initializer: @AwsCdkDsl CfnLambdaHook.() -> Unit = {},
): CfnLambdaHook = CfnLambdaHook(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLambdaHook(id: String, initializer: @AwsCdkDsl CfnLambdaHook.Builder.() -> Unit = {}): CfnLambdaHook = CfnLambdaHook.Builder.create(this, id).apply(initializer).build()
