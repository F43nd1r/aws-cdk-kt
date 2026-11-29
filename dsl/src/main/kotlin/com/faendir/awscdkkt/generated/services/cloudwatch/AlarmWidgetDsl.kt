package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.AlarmWidget

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildAlarmWidget(initializer: @AwsCdkDsl AlarmWidget.Builder.() -> Unit = {}): AlarmWidget = AlarmWidget.Builder.create().apply(initializer).build()
