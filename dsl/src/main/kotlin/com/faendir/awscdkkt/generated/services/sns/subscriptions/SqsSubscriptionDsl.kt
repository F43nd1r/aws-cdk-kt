package com.faendir.awscdkkt.generated.services.sns.subscriptions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.sns.subscriptions.SqsSubscription
import software.amazon.awscdk.services.sqs.IQueue

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSqsSubscription(queue: IQueue, initializer: @AwsCdkDsl SqsSubscription.Builder.() -> Unit = {}): SqsSubscription = SqsSubscription.Builder.create(queue).apply(initializer).build()
