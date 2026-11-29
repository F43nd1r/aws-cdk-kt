package com.faendir.awscdkkt.generated.services.securityagent

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.securityagent.CfnPrivateConnection
import software.amazon.awscdk.services.securityagent.CfnPrivateConnectionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPrivateConnection(
  id: String,
  props: CfnPrivateConnectionProps,
  initializer: @AwsCdkDsl CfnPrivateConnection.() -> Unit = {},
): CfnPrivateConnection = CfnPrivateConnection(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPrivateConnection(id: String, initializer: @AwsCdkDsl CfnPrivateConnection.Builder.() -> Unit = {}): CfnPrivateConnection = CfnPrivateConnection.Builder.create(this, id).apply(initializer).build()
