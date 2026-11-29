package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.PySparkStreamingJob
import software.amazon.awscdk.services.glue.PySparkStreamingJobProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.pySparkStreamingJob(
  id: String,
  props: PySparkStreamingJobProps,
  initializer: @AwsCdkDsl PySparkStreamingJob.() -> Unit = {},
): PySparkStreamingJob = PySparkStreamingJob(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildPySparkStreamingJob(id: String, initializer: @AwsCdkDsl PySparkStreamingJob.Builder.() -> Unit = {}): PySparkStreamingJob = PySparkStreamingJob.Builder.create(this, id).apply(initializer).build()
