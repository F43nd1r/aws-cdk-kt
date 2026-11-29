package com.faendir.awscdkkt.generated.interfaces.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.logs.LogStreamReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildLogStreamReference(initializer: @AwsCdkDsl LogStreamReference.Builder.() -> Unit = {}): LogStreamReference = LogStreamReference.Builder().apply(initializer).build()
