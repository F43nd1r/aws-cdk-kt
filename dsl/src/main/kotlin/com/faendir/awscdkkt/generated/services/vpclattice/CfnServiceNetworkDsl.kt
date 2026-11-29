package com.faendir.awscdkkt.generated.services.vpclattice

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.vpclattice.CfnServiceNetwork
import software.amazon.awscdk.services.vpclattice.CfnServiceNetworkProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnServiceNetwork(id: String, initializer: @AwsCdkDsl CfnServiceNetwork.() -> Unit = {}): CfnServiceNetwork = CfnServiceNetwork(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnServiceNetwork(
  id: String,
  props: CfnServiceNetworkProps,
  initializer: @AwsCdkDsl CfnServiceNetwork.() -> Unit = {},
): CfnServiceNetwork = CfnServiceNetwork(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnServiceNetwork(id: String, initializer: @AwsCdkDsl CfnServiceNetwork.Builder.() -> Unit = {}): CfnServiceNetwork = CfnServiceNetwork.Builder.create(this, id).apply(initializer).build()
