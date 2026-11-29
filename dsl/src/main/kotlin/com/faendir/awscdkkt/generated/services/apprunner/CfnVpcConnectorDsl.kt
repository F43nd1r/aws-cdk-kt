package com.faendir.awscdkkt.generated.services.apprunner

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apprunner.CfnVpcConnector
import software.amazon.awscdk.services.apprunner.CfnVpcConnectorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVpcConnector(
  id: String,
  props: CfnVpcConnectorProps,
  initializer: @AwsCdkDsl CfnVpcConnector.() -> Unit = {},
): CfnVpcConnector = CfnVpcConnector(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVpcConnector(id: String, initializer: @AwsCdkDsl CfnVpcConnector.Builder.() -> Unit = {}): CfnVpcConnector = CfnVpcConnector.Builder.create(this, id).apply(initializer).build()
