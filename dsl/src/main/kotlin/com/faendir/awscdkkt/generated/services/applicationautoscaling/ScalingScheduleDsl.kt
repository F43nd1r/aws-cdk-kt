package com.faendir.awscdkkt.generated.services.applicationautoscaling

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.applicationautoscaling.ScalingSchedule

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildScalingSchedule(initializer: @AwsCdkDsl ScalingSchedule.Builder.() -> Unit = {}): ScalingSchedule = ScalingSchedule.Builder().apply(initializer).build()
