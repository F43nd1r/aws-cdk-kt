package com.faendir.awscdkkt.generated.services.stepfunctions.tasks

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.stepfunctions.tasks.EcsEc2LaunchTarget

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildEcsEc2LaunchTarget(initializer: @AwsCdkDsl EcsEc2LaunchTarget.Builder.() -> Unit = {}): EcsEc2LaunchTarget = EcsEc2LaunchTarget.Builder.create().apply(initializer).build()
