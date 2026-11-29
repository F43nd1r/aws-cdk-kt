package com.faendir.awscdkkt.generated.interfaces.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.ec2.SecurityGroupIngressReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSecurityGroupIngressReference(initializer: @AwsCdkDsl SecurityGroupIngressReference.Builder.() -> Unit = {}): SecurityGroupIngressReference = SecurityGroupIngressReference.Builder().apply(initializer).build()
