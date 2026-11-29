package com.faendir.awscdkkt.generated.interfaces.elasticloadbalancing

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.elasticloadbalancing.LoadBalancerReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildLoadBalancerReference(initializer: @AwsCdkDsl LoadBalancerReference.Builder.() -> Unit = {}): LoadBalancerReference = LoadBalancerReference.Builder().apply(initializer).build()
