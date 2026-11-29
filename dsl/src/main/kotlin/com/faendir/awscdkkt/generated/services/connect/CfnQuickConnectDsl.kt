package com.faendir.awscdkkt.generated.services.connect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.connect.CfnQuickConnect
import software.amazon.awscdk.services.connect.CfnQuickConnectProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnQuickConnect(
  id: String,
  props: CfnQuickConnectProps,
  initializer: @AwsCdkDsl CfnQuickConnect.() -> Unit = {},
): CfnQuickConnect = CfnQuickConnect(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnQuickConnect(id: String, initializer: @AwsCdkDsl CfnQuickConnect.Builder.() -> Unit = {}): CfnQuickConnect = CfnQuickConnect.Builder.create(this, id).apply(initializer).build()
