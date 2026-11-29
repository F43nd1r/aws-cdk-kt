package com.faendir.awscdkkt.generated.services.mediaconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediaconnect.CfnBridge
import software.amazon.awscdk.services.mediaconnect.CfnBridgeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBridge(
  id: String,
  props: CfnBridgeProps,
  initializer: @AwsCdkDsl CfnBridge.() -> Unit = {},
): CfnBridge = CfnBridge(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnBridge(id: String, initializer: @AwsCdkDsl CfnBridge.Builder.() -> Unit = {}): CfnBridge = CfnBridge.Builder.create(this, id).apply(initializer).build()
