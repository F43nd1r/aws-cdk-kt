package com.faendir.awscdkkt.generated.services.autoscaling

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.autoscaling.ScalingInterval

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildScalingInterval(initializer: @AwsCdkDsl ScalingInterval.Builder.() -> Unit = {}): ScalingInterval = ScalingInterval.Builder().apply(initializer).build()
