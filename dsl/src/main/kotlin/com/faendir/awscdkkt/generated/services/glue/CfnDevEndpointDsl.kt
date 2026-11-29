package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.CfnDevEndpoint
import software.amazon.awscdk.services.glue.CfnDevEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDevEndpoint(
  id: String,
  props: CfnDevEndpointProps,
  initializer: @AwsCdkDsl CfnDevEndpoint.() -> Unit = {},
): CfnDevEndpoint = CfnDevEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDevEndpoint(id: String, initializer: @AwsCdkDsl CfnDevEndpoint.Builder.() -> Unit = {}): CfnDevEndpoint = CfnDevEndpoint.Builder.create(this, id).apply(initializer).build()
