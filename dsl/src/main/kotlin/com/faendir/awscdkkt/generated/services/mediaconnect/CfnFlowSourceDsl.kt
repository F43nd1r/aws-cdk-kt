package com.faendir.awscdkkt.generated.services.mediaconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediaconnect.CfnFlowSource
import software.amazon.awscdk.services.mediaconnect.CfnFlowSourceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFlowSource(
  id: String,
  props: CfnFlowSourceProps,
  initializer: @AwsCdkDsl CfnFlowSource.() -> Unit = {},
): CfnFlowSource = CfnFlowSource(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFlowSource(id: String, initializer: @AwsCdkDsl CfnFlowSource.Builder.() -> Unit = {}): CfnFlowSource = CfnFlowSource.Builder.create(this, id).apply(initializer).build()
