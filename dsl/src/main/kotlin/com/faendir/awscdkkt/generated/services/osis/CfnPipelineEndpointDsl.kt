package com.faendir.awscdkkt.generated.services.osis

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.osis.CfnPipelineEndpoint
import software.amazon.awscdk.services.osis.CfnPipelineEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPipelineEndpoint(
  id: String,
  props: CfnPipelineEndpointProps,
  initializer: @AwsCdkDsl CfnPipelineEndpoint.() -> Unit = {},
): CfnPipelineEndpoint = CfnPipelineEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPipelineEndpoint(id: String, initializer: @AwsCdkDsl CfnPipelineEndpoint.Builder.() -> Unit = {}): CfnPipelineEndpoint = CfnPipelineEndpoint.Builder.create(this, id).apply(initializer).build()
