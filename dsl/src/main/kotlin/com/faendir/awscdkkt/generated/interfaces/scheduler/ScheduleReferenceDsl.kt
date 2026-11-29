package com.faendir.awscdkkt.generated.interfaces.scheduler

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.scheduler.ScheduleReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildScheduleReference(initializer: @AwsCdkDsl ScheduleReference.Builder.() -> Unit = {}): ScheduleReference = ScheduleReference.Builder().apply(initializer).build()
