package com.faendir.awscdkkt.generated.services.autoscaling

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.autoscaling.StepScalingAction
import software.amazon.awscdk.services.autoscaling.StepScalingActionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.stepScalingAction(
  id: String,
  props: StepScalingActionProps,
  initializer: @AwsCdkDsl StepScalingAction.() -> Unit = {},
): StepScalingAction = StepScalingAction(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildStepScalingAction(id: String, initializer: @AwsCdkDsl StepScalingAction.Builder.() -> Unit = {}): StepScalingAction = StepScalingAction.Builder.create(this, id).apply(initializer).build()
