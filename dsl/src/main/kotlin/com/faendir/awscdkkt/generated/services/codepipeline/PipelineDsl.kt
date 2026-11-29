package com.faendir.awscdkkt.generated.services.codepipeline

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.codepipeline.Pipeline
import software.amazon.awscdk.services.codepipeline.PipelineProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.pipeline(id: String, initializer: @AwsCdkDsl Pipeline.() -> Unit = {}): Pipeline = Pipeline(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.pipeline(
  id: String,
  props: PipelineProps,
  initializer: @AwsCdkDsl Pipeline.() -> Unit = {},
): Pipeline = Pipeline(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildPipeline(id: String, initializer: @AwsCdkDsl Pipeline.Builder.() -> Unit = {}): Pipeline = Pipeline.Builder.create(this, id).apply(initializer).build()
