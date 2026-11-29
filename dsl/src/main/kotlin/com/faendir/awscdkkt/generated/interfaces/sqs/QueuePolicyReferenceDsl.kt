package com.faendir.awscdkkt.generated.interfaces.sqs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.sqs.QueuePolicyReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildQueuePolicyReference(initializer: @AwsCdkDsl QueuePolicyReference.Builder.() -> Unit = {}): QueuePolicyReference = QueuePolicyReference.Builder().apply(initializer).build()
