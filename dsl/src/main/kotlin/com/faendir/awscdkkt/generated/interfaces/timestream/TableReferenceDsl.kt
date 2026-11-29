package com.faendir.awscdkkt.generated.interfaces.timestream

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.timestream.TableReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTableReference(initializer: @AwsCdkDsl TableReference.Builder.() -> Unit = {}): TableReference = TableReference.Builder().apply(initializer).build()
