package com.faendir.awscdkkt.generated.services.ecs.patterns

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ecs.patterns.NetworkMultipleTargetGroupsFargateService
import software.amazon.awscdk.services.ecs.patterns.NetworkMultipleTargetGroupsFargateServiceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.networkMultipleTargetGroupsFargateService(id: String, initializer: @AwsCdkDsl NetworkMultipleTargetGroupsFargateService.() -> Unit = {}): NetworkMultipleTargetGroupsFargateService = NetworkMultipleTargetGroupsFargateService(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.networkMultipleTargetGroupsFargateService(
  id: String,
  props: NetworkMultipleTargetGroupsFargateServiceProps,
  initializer: @AwsCdkDsl NetworkMultipleTargetGroupsFargateService.() -> Unit = {},
): NetworkMultipleTargetGroupsFargateService = NetworkMultipleTargetGroupsFargateService(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildNetworkMultipleTargetGroupsFargateService(id: String, initializer: @AwsCdkDsl NetworkMultipleTargetGroupsFargateService.Builder.() -> Unit = {}): NetworkMultipleTargetGroupsFargateService = NetworkMultipleTargetGroupsFargateService.Builder.create(this, id).apply(initializer).build()
