package com.faendir.awscdkkt.generated.interfaces.kinesis

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.kinesis.ChannelReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildChannelReference(initializer: @AwsCdkDsl ChannelReference.Builder.() -> Unit = {}): ChannelReference = ChannelReference.Builder().apply(initializer).build()
