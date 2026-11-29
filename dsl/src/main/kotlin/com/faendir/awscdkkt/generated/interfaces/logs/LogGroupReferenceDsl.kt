package com.faendir.awscdkkt.generated.interfaces.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.logs.LogGroupReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildLogGroupReference(initializer: @AwsCdkDsl LogGroupReference.Builder.() -> Unit = {}): LogGroupReference = LogGroupReference.Builder().apply(initializer).build()
