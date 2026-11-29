package com.faendir.awscdkkt.generated.services.kinesis

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.kinesis.StreamProps

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildStreamProps(initializer: @AwsCdkDsl StreamProps.Builder.() -> Unit = {}): StreamProps = StreamProps.Builder().apply(initializer).build()
