package com.faendir.awscdkkt.generated.services.appconfig

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appconfig.CfnDeploymentStrategy
import software.amazon.awscdk.services.appconfig.CfnDeploymentStrategyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDeploymentStrategy(
  id: String,
  props: CfnDeploymentStrategyProps,
  initializer: @AwsCdkDsl CfnDeploymentStrategy.() -> Unit = {},
): CfnDeploymentStrategy = CfnDeploymentStrategy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDeploymentStrategy(id: String, initializer: @AwsCdkDsl CfnDeploymentStrategy.Builder.() -> Unit = {}): CfnDeploymentStrategy = CfnDeploymentStrategy.Builder.create(this, id).apply(initializer).build()
