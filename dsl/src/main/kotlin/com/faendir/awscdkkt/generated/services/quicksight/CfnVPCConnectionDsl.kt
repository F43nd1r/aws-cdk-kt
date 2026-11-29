package com.faendir.awscdkkt.generated.services.quicksight

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.quicksight.CfnVPCConnection
import software.amazon.awscdk.services.quicksight.CfnVPCConnectionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVPCConnection(id: String, initializer: @AwsCdkDsl CfnVPCConnection.() -> Unit = {}): CfnVPCConnection = CfnVPCConnection(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVPCConnection(
  id: String,
  props: CfnVPCConnectionProps,
  initializer: @AwsCdkDsl CfnVPCConnection.() -> Unit = {},
): CfnVPCConnection = CfnVPCConnection(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVPCConnection(id: String, initializer: @AwsCdkDsl CfnVPCConnection.Builder.() -> Unit = {}): CfnVPCConnection = CfnVPCConnection.Builder.create(this, id).apply(initializer).build()
