package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.ScalaSparkEtlJob
import software.amazon.awscdk.services.glue.ScalaSparkEtlJobProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.scalaSparkEtlJob(
  id: String,
  props: ScalaSparkEtlJobProps,
  initializer: @AwsCdkDsl ScalaSparkEtlJob.() -> Unit = {},
): ScalaSparkEtlJob = ScalaSparkEtlJob(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildScalaSparkEtlJob(id: String, initializer: @AwsCdkDsl ScalaSparkEtlJob.Builder.() -> Unit = {}): ScalaSparkEtlJob = ScalaSparkEtlJob.Builder.create(this, id).apply(initializer).build()
