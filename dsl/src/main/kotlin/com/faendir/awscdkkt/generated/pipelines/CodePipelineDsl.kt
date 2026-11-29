package com.faendir.awscdkkt.generated.pipelines

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.pipelines.CodePipeline
import software.amazon.awscdk.pipelines.CodePipelineProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.codePipeline(
  id: String,
  props: CodePipelineProps,
  initializer: @AwsCdkDsl CodePipeline.() -> Unit = {},
): CodePipeline = CodePipeline(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCodePipeline(id: String, initializer: @AwsCdkDsl CodePipeline.Builder.() -> Unit = {}): CodePipeline = CodePipeline.Builder.create(this, id).apply(initializer).build()
