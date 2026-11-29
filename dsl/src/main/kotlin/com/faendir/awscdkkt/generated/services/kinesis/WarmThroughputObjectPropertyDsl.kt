package com.faendir.awscdkkt.generated.services.kinesis

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.kinesis.CfnStream

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildWarmThroughputObjectProperty(initializer: @AwsCdkDsl CfnStream.WarmThroughputObjectProperty.Builder.() -> Unit = {}): CfnStream.WarmThroughputObjectProperty = CfnStream.WarmThroughputObjectProperty.Builder().apply(initializer).build()
