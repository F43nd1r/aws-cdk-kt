package com.faendir.awscdkkt.generated.interfaces.timestream

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.timestream.DatabaseReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDatabaseReference(initializer: @AwsCdkDsl DatabaseReference.Builder.() -> Unit = {}): DatabaseReference = DatabaseReference.Builder().apply(initializer).build()
