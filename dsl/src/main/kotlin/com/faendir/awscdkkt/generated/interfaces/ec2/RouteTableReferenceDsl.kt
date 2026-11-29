package com.faendir.awscdkkt.generated.interfaces.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.ec2.RouteTableReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildRouteTableReference(initializer: @AwsCdkDsl RouteTableReference.Builder.() -> Unit = {}): RouteTableReference = RouteTableReference.Builder().apply(initializer).build()
