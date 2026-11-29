package com.faendir.awscdkkt.generated.services.codedeploy

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.codedeploy.CfnDeploymentConfig
import software.amazon.awscdk.services.codedeploy.CfnDeploymentConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDeploymentConfig(id: String, initializer: @AwsCdkDsl CfnDeploymentConfig.() -> Unit = {}): CfnDeploymentConfig = CfnDeploymentConfig(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDeploymentConfig(
  id: String,
  props: CfnDeploymentConfigProps,
  initializer: @AwsCdkDsl CfnDeploymentConfig.() -> Unit = {},
): CfnDeploymentConfig = CfnDeploymentConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDeploymentConfig(id: String, initializer: @AwsCdkDsl CfnDeploymentConfig.Builder.() -> Unit = {}): CfnDeploymentConfig = CfnDeploymentConfig.Builder.create(this, id).apply(initializer).build()
