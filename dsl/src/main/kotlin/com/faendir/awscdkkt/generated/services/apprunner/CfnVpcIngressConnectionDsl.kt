package com.faendir.awscdkkt.generated.services.apprunner

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apprunner.CfnVpcIngressConnection
import software.amazon.awscdk.services.apprunner.CfnVpcIngressConnectionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVpcIngressConnection(
  id: String,
  props: CfnVpcIngressConnectionProps,
  initializer: @AwsCdkDsl CfnVpcIngressConnection.() -> Unit = {},
): CfnVpcIngressConnection = CfnVpcIngressConnection(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVpcIngressConnection(id: String, initializer: @AwsCdkDsl CfnVpcIngressConnection.Builder.() -> Unit = {}): CfnVpcIngressConnection = CfnVpcIngressConnection.Builder.create(this, id).apply(initializer).build()
