package com.faendir.awscdkkt.generated.services.storagegateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.storagegateway.CfnTape
import software.amazon.awscdk.services.storagegateway.CfnTapeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTape(
  id: String,
  props: CfnTapeProps,
  initializer: @AwsCdkDsl CfnTape.() -> Unit = {},
): CfnTape = CfnTape(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTape(id: String, initializer: @AwsCdkDsl CfnTape.Builder.() -> Unit = {}): CfnTape = CfnTape.Builder.create(this, id).apply(initializer).build()
