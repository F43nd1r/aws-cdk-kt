package com.faendir.awscdkkt.generated.interfaces.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.cloudwatch.LogAlarmReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildLogAlarmReference(initializer: @AwsCdkDsl LogAlarmReference.Builder.() -> Unit = {}): LogAlarmReference = LogAlarmReference.Builder().apply(initializer).build()
