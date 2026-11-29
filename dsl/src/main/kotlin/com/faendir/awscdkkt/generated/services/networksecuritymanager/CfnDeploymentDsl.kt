package com.faendir.awscdkkt.generated.services.networksecuritymanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.networksecuritymanager.CfnDeployment
import software.amazon.awscdk.services.networksecuritymanager.CfnDeploymentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDeployment(
  id: String,
  props: CfnDeploymentProps,
  initializer: @AwsCdkDsl CfnDeployment.() -> Unit = {},
): CfnDeployment = CfnDeployment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDeployment(id: String, initializer: @AwsCdkDsl CfnDeployment.Builder.() -> Unit = {}): CfnDeployment = CfnDeployment.Builder.create(this, id).apply(initializer).build()
