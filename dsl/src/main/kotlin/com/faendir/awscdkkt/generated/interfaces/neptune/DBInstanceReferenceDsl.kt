package com.faendir.awscdkkt.generated.interfaces.neptune

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.neptune.DBInstanceReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDBInstanceReference(initializer: @AwsCdkDsl DBInstanceReference.Builder.() -> Unit = {}): DBInstanceReference = DBInstanceReference.Builder().apply(initializer).build()
