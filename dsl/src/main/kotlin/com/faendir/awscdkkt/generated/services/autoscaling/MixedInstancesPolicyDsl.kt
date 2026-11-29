package com.faendir.awscdkkt.generated.services.autoscaling

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.autoscaling.MixedInstancesPolicy

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildMixedInstancesPolicy(initializer: @AwsCdkDsl MixedInstancesPolicy.Builder.() -> Unit = {}): MixedInstancesPolicy = MixedInstancesPolicy.Builder().apply(initializer).build()
