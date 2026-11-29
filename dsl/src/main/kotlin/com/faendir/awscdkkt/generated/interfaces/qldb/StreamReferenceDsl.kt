package com.faendir.awscdkkt.generated.interfaces.qldb

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.qldb.StreamReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildStreamReference(initializer: @AwsCdkDsl StreamReference.Builder.() -> Unit = {}): StreamReference = StreamReference.Builder().apply(initializer).build()
