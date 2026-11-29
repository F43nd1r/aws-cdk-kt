package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnSecondaryNetwork
import software.amazon.awscdk.services.ec2.CfnSecondaryNetworkProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSecondaryNetwork(
  id: String,
  props: CfnSecondaryNetworkProps,
  initializer: @AwsCdkDsl CfnSecondaryNetwork.() -> Unit = {},
): CfnSecondaryNetwork = CfnSecondaryNetwork(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSecondaryNetwork(id: String, initializer: @AwsCdkDsl CfnSecondaryNetwork.Builder.() -> Unit = {}): CfnSecondaryNetwork = CfnSecondaryNetwork.Builder.create(this, id).apply(initializer).build()
