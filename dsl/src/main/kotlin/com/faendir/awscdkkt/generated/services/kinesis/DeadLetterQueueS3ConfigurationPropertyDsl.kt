package com.faendir.awscdkkt.generated.services.kinesis

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.kinesis.CfnChannel

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDeadLetterQueueS3ConfigurationProperty(initializer: @AwsCdkDsl CfnChannel.DeadLetterQueueS3ConfigurationProperty.Builder.() -> Unit = {}): CfnChannel.DeadLetterQueueS3ConfigurationProperty = CfnChannel.DeadLetterQueueS3ConfigurationProperty.Builder().apply(initializer).build()
