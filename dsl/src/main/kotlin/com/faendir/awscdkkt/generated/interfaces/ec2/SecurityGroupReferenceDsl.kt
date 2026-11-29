package com.faendir.awscdkkt.generated.interfaces.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.ec2.SecurityGroupReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSecurityGroupReference(initializer: @AwsCdkDsl SecurityGroupReference.Builder.() -> Unit = {}): SecurityGroupReference = SecurityGroupReference.Builder().apply(initializer).build()
