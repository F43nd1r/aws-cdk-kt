package com.faendir.awscdkkt.generated.services.comprehend

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.comprehend.CfnEntityRecognizerEndpoint
import software.amazon.awscdk.services.comprehend.CfnEntityRecognizerEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEntityRecognizerEndpoint(
  id: String,
  props: CfnEntityRecognizerEndpointProps,
  initializer: @AwsCdkDsl CfnEntityRecognizerEndpoint.() -> Unit = {},
): CfnEntityRecognizerEndpoint = CfnEntityRecognizerEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEntityRecognizerEndpoint(id: String, initializer: @AwsCdkDsl CfnEntityRecognizerEndpoint.Builder.() -> Unit = {}): CfnEntityRecognizerEndpoint = CfnEntityRecognizerEndpoint.Builder.create(this, id).apply(initializer).build()
