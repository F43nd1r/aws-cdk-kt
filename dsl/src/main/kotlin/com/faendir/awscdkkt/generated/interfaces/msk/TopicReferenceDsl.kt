package com.faendir.awscdkkt.generated.interfaces.msk

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.msk.TopicReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTopicReference(initializer: @AwsCdkDsl TopicReference.Builder.() -> Unit = {}): TopicReference = TopicReference.Builder().apply(initializer).build()
