package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.CfnRuntime
import software.amazon.awscdk.services.lambda.CfnRuntimeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRuntime(
  id: String,
  props: CfnRuntimeProps,
  initializer: @AwsCdkDsl CfnRuntime.() -> Unit = {},
): CfnRuntime = CfnRuntime(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRuntime(id: String, initializer: @AwsCdkDsl CfnRuntime.Builder.() -> Unit = {}): CfnRuntime = CfnRuntime.Builder.create(this, id).apply(initializer).build()
