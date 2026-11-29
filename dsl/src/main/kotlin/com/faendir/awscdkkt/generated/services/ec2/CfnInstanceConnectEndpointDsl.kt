package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnInstanceConnectEndpoint
import software.amazon.awscdk.services.ec2.CfnInstanceConnectEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInstanceConnectEndpoint(
  id: String,
  props: CfnInstanceConnectEndpointProps,
  initializer: @AwsCdkDsl CfnInstanceConnectEndpoint.() -> Unit = {},
): CfnInstanceConnectEndpoint = CfnInstanceConnectEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnInstanceConnectEndpoint(id: String, initializer: @AwsCdkDsl CfnInstanceConnectEndpoint.Builder.() -> Unit = {}): CfnInstanceConnectEndpoint = CfnInstanceConnectEndpoint.Builder.create(this, id).apply(initializer).build()
