package com.faendir.awscdkkt.generated.services.mediaconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediaconnect.CfnSourceEndpoint
import software.amazon.awscdk.services.mediaconnect.CfnSourceEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSourceEndpoint(
  id: String,
  props: CfnSourceEndpointProps,
  initializer: @AwsCdkDsl CfnSourceEndpoint.() -> Unit = {},
): CfnSourceEndpoint = CfnSourceEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSourceEndpoint(id: String, initializer: @AwsCdkDsl CfnSourceEndpoint.Builder.() -> Unit = {}): CfnSourceEndpoint = CfnSourceEndpoint.Builder.create(this, id).apply(initializer).build()
