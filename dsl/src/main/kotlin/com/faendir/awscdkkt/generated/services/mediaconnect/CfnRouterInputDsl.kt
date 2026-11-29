package com.faendir.awscdkkt.generated.services.mediaconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediaconnect.CfnRouterInput
import software.amazon.awscdk.services.mediaconnect.CfnRouterInputProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRouterInput(
  id: String,
  props: CfnRouterInputProps,
  initializer: @AwsCdkDsl CfnRouterInput.() -> Unit = {},
): CfnRouterInput = CfnRouterInput(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRouterInput(id: String, initializer: @AwsCdkDsl CfnRouterInput.Builder.() -> Unit = {}): CfnRouterInput = CfnRouterInput.Builder.create(this, id).apply(initializer).build()
