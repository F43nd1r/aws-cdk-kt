package com.faendir.awscdkkt.generated.interfaces.docdb

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.docdb.DBInstanceReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDBInstanceReference(initializer: @AwsCdkDsl DBInstanceReference.Builder.() -> Unit = {}): DBInstanceReference = DBInstanceReference.Builder().apply(initializer).build()
