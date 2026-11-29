package com.faendir.awscdkkt.generated.services.mediapackage

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediapackage.CfnOriginEndpoint
import software.amazon.awscdk.services.mediapackage.CfnOriginEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOriginEndpoint(
  id: String,
  props: CfnOriginEndpointProps,
  initializer: @AwsCdkDsl CfnOriginEndpoint.() -> Unit = {},
): CfnOriginEndpoint = CfnOriginEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnOriginEndpoint(id: String, initializer: @AwsCdkDsl CfnOriginEndpoint.Builder.() -> Unit = {}): CfnOriginEndpoint = CfnOriginEndpoint.Builder.create(this, id).apply(initializer).build()
