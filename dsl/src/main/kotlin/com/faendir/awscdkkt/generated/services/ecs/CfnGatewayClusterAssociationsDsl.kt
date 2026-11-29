package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ecs.CfnGatewayClusterAssociations
import software.amazon.awscdk.services.ecs.CfnGatewayClusterAssociationsProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnGatewayClusterAssociations(
  id: String,
  props: CfnGatewayClusterAssociationsProps,
  initializer: @AwsCdkDsl CfnGatewayClusterAssociations.() -> Unit = {},
): CfnGatewayClusterAssociations = CfnGatewayClusterAssociations(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnGatewayClusterAssociations(id: String, initializer: @AwsCdkDsl CfnGatewayClusterAssociations.Builder.() -> Unit = {}): CfnGatewayClusterAssociations = CfnGatewayClusterAssociations.Builder.create(this, id).apply(initializer).build()
