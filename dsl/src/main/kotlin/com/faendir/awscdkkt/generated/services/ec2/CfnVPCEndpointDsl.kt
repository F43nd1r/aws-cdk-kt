package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnVPCEndpoint
import software.amazon.awscdk.services.ec2.CfnVPCEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVPCEndpoint(
  id: String,
  props: CfnVPCEndpointProps,
  initializer: @AwsCdkDsl CfnVPCEndpoint.() -> Unit = {},
): CfnVPCEndpoint = CfnVPCEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVPCEndpoint(id: String, initializer: @AwsCdkDsl CfnVPCEndpoint.Builder.() -> Unit = {}): CfnVPCEndpoint = CfnVPCEndpoint.Builder.create(this, id).apply(initializer).build()
