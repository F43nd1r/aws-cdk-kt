package com.faendir.awscdkkt.generated.services.codedeploy

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.codedeploy.ServerDeploymentConfig
import software.amazon.awscdk.services.codedeploy.ServerDeploymentConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.serverDeploymentConfig(
  id: String,
  props: ServerDeploymentConfigProps,
  initializer: @AwsCdkDsl ServerDeploymentConfig.() -> Unit = {},
): ServerDeploymentConfig = ServerDeploymentConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildServerDeploymentConfig(id: String, initializer: @AwsCdkDsl ServerDeploymentConfig.Builder.() -> Unit = {}): ServerDeploymentConfig = ServerDeploymentConfig.Builder.create(this, id).apply(initializer).build()
