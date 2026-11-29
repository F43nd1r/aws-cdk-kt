package com.faendir.awscdkkt.generated.services.applicationautoscaling

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.applicationautoscaling.ScalingInterval

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildScalingInterval(initializer: @AwsCdkDsl ScalingInterval.Builder.() -> Unit = {}): ScalingInterval = ScalingInterval.Builder().apply(initializer).build()
