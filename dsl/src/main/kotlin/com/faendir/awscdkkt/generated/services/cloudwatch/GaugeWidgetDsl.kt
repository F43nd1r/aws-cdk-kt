package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.GaugeWidget

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildGaugeWidget(initializer: @AwsCdkDsl GaugeWidget.Builder.() -> Unit = {}): GaugeWidget = GaugeWidget.Builder.create().apply(initializer).build()
