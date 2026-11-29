package com.faendir.awscdkkt.generated.services.mediaconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediaconnect.CfnBridgeSource
import software.amazon.awscdk.services.mediaconnect.CfnBridgeSourceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBridgeSource(
  id: String,
  props: CfnBridgeSourceProps,
  initializer: @AwsCdkDsl CfnBridgeSource.() -> Unit = {},
): CfnBridgeSource = CfnBridgeSource(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnBridgeSource(id: String, initializer: @AwsCdkDsl CfnBridgeSource.Builder.() -> Unit = {}): CfnBridgeSource = CfnBridgeSource.Builder.create(this, id).apply(initializer).build()
