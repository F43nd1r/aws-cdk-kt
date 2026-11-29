package com.faendir.awscdkkt.generated.services.stepfunctions.tasks

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.stepfunctions.tasks.SageMakerCreateEndpoint
import software.amazon.awscdk.services.stepfunctions.tasks.SageMakerCreateEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.sageMakerCreateEndpoint(
  id: String,
  props: SageMakerCreateEndpointProps,
  initializer: @AwsCdkDsl SageMakerCreateEndpoint.() -> Unit = {},
): SageMakerCreateEndpoint = SageMakerCreateEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildSageMakerCreateEndpoint(id: String, initializer: @AwsCdkDsl SageMakerCreateEndpoint.Builder.() -> Unit = {}): SageMakerCreateEndpoint = SageMakerCreateEndpoint.Builder.create(this, id).apply(initializer).build()
