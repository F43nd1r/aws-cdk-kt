package com.faendir.awscdkkt.generated

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.Stage
import software.amazon.awscdk.StageProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.stage(id: String, initializer: @AwsCdkDsl Stage.() -> Unit = {}): Stage = Stage(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.stage(
  id: String,
  props: StageProps,
  initializer: @AwsCdkDsl Stage.() -> Unit = {},
): Stage = Stage(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildStage(id: String, initializer: @AwsCdkDsl Stage.Builder.() -> Unit = {}): Stage = Stage.Builder.create(this, id).apply(initializer).build()
