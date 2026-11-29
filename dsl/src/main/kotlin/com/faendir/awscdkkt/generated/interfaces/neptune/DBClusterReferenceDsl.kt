package com.faendir.awscdkkt.generated.interfaces.neptune

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.neptune.DBClusterReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDBClusterReference(initializer: @AwsCdkDsl DBClusterReference.Builder.() -> Unit = {}): DBClusterReference = DBClusterReference.Builder().apply(initializer).build()
