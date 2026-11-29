package com.faendir.awscdkkt.generated.services.iotsitewise

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iotsitewise.CfnTask
import software.amazon.awscdk.services.iotsitewise.CfnTaskProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTask(
  id: String,
  props: CfnTaskProps,
  initializer: @AwsCdkDsl CfnTask.() -> Unit = {},
): CfnTask = CfnTask(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTask(id: String, initializer: @AwsCdkDsl CfnTask.Builder.() -> Unit = {}): CfnTask = CfnTask.Builder.create(this, id).apply(initializer).build()
