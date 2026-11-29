package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.DockerImageFunction
import software.amazon.awscdk.services.lambda.DockerImageFunctionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.dockerImageFunction(
  id: String,
  props: DockerImageFunctionProps,
  initializer: @AwsCdkDsl DockerImageFunction.() -> Unit = {},
): DockerImageFunction = DockerImageFunction(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildDockerImageFunction(id: String, initializer: @AwsCdkDsl DockerImageFunction.Builder.() -> Unit = {}): DockerImageFunction = DockerImageFunction.Builder.create(this, id).apply(initializer).build()
