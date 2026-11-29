package com.faendir.awscdkkt.generated.interfaces.rds

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.rds.DBSecurityGroupReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDBSecurityGroupReference(initializer: @AwsCdkDsl DBSecurityGroupReference.Builder.() -> Unit = {}): DBSecurityGroupReference = DBSecurityGroupReference.Builder().apply(initializer).build()
