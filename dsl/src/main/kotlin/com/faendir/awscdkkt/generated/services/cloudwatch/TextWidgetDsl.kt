package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.TextWidget

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTextWidget(initializer: @AwsCdkDsl TextWidget.Builder.() -> Unit = {}): TextWidget = TextWidget.Builder.create().apply(initializer).build()
