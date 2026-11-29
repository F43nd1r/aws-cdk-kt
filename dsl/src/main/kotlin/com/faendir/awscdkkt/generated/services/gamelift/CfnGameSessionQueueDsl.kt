package com.faendir.awscdkkt.generated.services.gamelift

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.gamelift.CfnGameSessionQueue
import software.amazon.awscdk.services.gamelift.CfnGameSessionQueueProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnGameSessionQueue(
  id: String,
  props: CfnGameSessionQueueProps,
  initializer: @AwsCdkDsl CfnGameSessionQueue.() -> Unit = {},
): CfnGameSessionQueue = CfnGameSessionQueue(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnGameSessionQueue(id: String, initializer: @AwsCdkDsl CfnGameSessionQueue.Builder.() -> Unit = {}): CfnGameSessionQueue = CfnGameSessionQueue.Builder.create(this, id).apply(initializer).build()
