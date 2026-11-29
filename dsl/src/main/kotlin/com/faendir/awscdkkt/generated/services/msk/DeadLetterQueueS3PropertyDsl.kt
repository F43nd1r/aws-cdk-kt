package com.faendir.awscdkkt.generated.services.msk

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.msk.CfnChannel

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDeadLetterQueueS3Property(initializer: @AwsCdkDsl CfnChannel.DeadLetterQueueS3Property.Builder.() -> Unit = {}): CfnChannel.DeadLetterQueueS3Property = CfnChannel.DeadLetterQueueS3Property.Builder().apply(initializer).build()
