@file:Suppress("DEPRECATION")

package com.faendir.awscdkkt.generated.cxapi

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Deprecated
import kotlin.Suppress
import kotlin.Unit
import software.amazon.awscdk.cxapi.VpcSubnetGroup

@Deprecated(message = "software.amazon.awscdk.cxapi.VpcSubnetGroup is deprecated in CDK.")
@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildVpcSubnetGroup(initializer: @AwsCdkDsl VpcSubnetGroup.Builder.() -> Unit = {}): VpcSubnetGroup = VpcSubnetGroup.Builder().apply(initializer).build()
