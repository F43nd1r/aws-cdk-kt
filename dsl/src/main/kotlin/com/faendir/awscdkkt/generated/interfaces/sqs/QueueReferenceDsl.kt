package com.faendir.awscdkkt.generated.interfaces.sqs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.sqs.QueueReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildQueueReference(initializer: @AwsCdkDsl QueueReference.Builder.() -> Unit = {}): QueueReference = QueueReference.Builder().apply(initializer).build()
