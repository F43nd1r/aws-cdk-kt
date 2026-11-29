package com.faendir.awscdkkt.generated.services.mediaconvert

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediaconvert.CfnQueue
import software.amazon.awscdk.services.mediaconvert.CfnQueueProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnQueue(id: String, initializer: @AwsCdkDsl CfnQueue.() -> Unit = {}): CfnQueue = CfnQueue(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnQueue(
  id: String,
  props: CfnQueueProps,
  initializer: @AwsCdkDsl CfnQueue.() -> Unit = {},
): CfnQueue = CfnQueue(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnQueue(id: String, initializer: @AwsCdkDsl CfnQueue.Builder.() -> Unit = {}): CfnQueue = CfnQueue.Builder.create(this, id).apply(initializer).build()
