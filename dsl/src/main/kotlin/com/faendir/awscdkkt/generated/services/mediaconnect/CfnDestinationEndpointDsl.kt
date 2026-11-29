package com.faendir.awscdkkt.generated.services.mediaconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediaconnect.CfnDestinationEndpoint
import software.amazon.awscdk.services.mediaconnect.CfnDestinationEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDestinationEndpoint(
  id: String,
  props: CfnDestinationEndpointProps,
  initializer: @AwsCdkDsl CfnDestinationEndpoint.() -> Unit = {},
): CfnDestinationEndpoint = CfnDestinationEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDestinationEndpoint(id: String, initializer: @AwsCdkDsl CfnDestinationEndpoint.Builder.() -> Unit = {}): CfnDestinationEndpoint = CfnDestinationEndpoint.Builder.create(this, id).apply(initializer).build()
