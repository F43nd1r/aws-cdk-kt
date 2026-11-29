package com.faendir.awscdkkt.generated.interfaces.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.cloudwatch.AlarmReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildAlarmReference(initializer: @AwsCdkDsl AlarmReference.Builder.() -> Unit = {}): AlarmReference = AlarmReference.Builder().apply(initializer).build()
