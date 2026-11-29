package com.faendir.awscdkkt.generated.interfaces.rds

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.rds.DBInstanceReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDBInstanceReference(initializer: @AwsCdkDsl DBInstanceReference.Builder.() -> Unit = {}): DBInstanceReference = DBInstanceReference.Builder().apply(initializer).build()
