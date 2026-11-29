package com.faendir.awscdkkt.generated.services.ecs.patterns

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ecs.patterns.NetworkLoadBalancedFargateService
import software.amazon.awscdk.services.ecs.patterns.NetworkLoadBalancedFargateServiceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.networkLoadBalancedFargateService(id: String, initializer: @AwsCdkDsl NetworkLoadBalancedFargateService.() -> Unit = {}): NetworkLoadBalancedFargateService = NetworkLoadBalancedFargateService(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.networkLoadBalancedFargateService(
  id: String,
  props: NetworkLoadBalancedFargateServiceProps,
  initializer: @AwsCdkDsl NetworkLoadBalancedFargateService.() -> Unit = {},
): NetworkLoadBalancedFargateService = NetworkLoadBalancedFargateService(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildNetworkLoadBalancedFargateService(id: String, initializer: @AwsCdkDsl NetworkLoadBalancedFargateService.Builder.() -> Unit = {}): NetworkLoadBalancedFargateService = NetworkLoadBalancedFargateService.Builder.create(this, id).apply(initializer).build()
