package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.ScalaSparkStreamingJob
import software.amazon.awscdk.services.glue.ScalaSparkStreamingJobProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.scalaSparkStreamingJob(
  id: String,
  props: ScalaSparkStreamingJobProps,
  initializer: @AwsCdkDsl ScalaSparkStreamingJob.() -> Unit = {},
): ScalaSparkStreamingJob = ScalaSparkStreamingJob(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildScalaSparkStreamingJob(id: String, initializer: @AwsCdkDsl ScalaSparkStreamingJob.Builder.() -> Unit = {}): ScalaSparkStreamingJob = ScalaSparkStreamingJob.Builder.create(this, id).apply(initializer).build()
