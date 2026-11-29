package com.faendir.awscdkkt.generated.interfaces.cassandra

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.cassandra.KeyspaceReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildKeyspaceReference(initializer: @AwsCdkDsl KeyspaceReference.Builder.() -> Unit = {}): KeyspaceReference = KeyspaceReference.Builder().apply(initializer).build()
