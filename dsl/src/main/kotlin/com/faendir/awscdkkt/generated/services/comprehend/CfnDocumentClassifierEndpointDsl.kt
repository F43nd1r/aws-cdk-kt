package com.faendir.awscdkkt.generated.services.comprehend

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.comprehend.CfnDocumentClassifierEndpoint
import software.amazon.awscdk.services.comprehend.CfnDocumentClassifierEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDocumentClassifierEndpoint(
  id: String,
  props: CfnDocumentClassifierEndpointProps,
  initializer: @AwsCdkDsl CfnDocumentClassifierEndpoint.() -> Unit = {},
): CfnDocumentClassifierEndpoint = CfnDocumentClassifierEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDocumentClassifierEndpoint(id: String, initializer: @AwsCdkDsl CfnDocumentClassifierEndpoint.Builder.() -> Unit = {}): CfnDocumentClassifierEndpoint = CfnDocumentClassifierEndpoint.Builder.create(this, id).apply(initializer).build()
