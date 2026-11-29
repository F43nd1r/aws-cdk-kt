package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.ScalaSparkFlexEtlJob
import software.amazon.awscdk.services.glue.ScalaSparkFlexEtlJobProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.scalaSparkFlexEtlJob(
  id: String,
  props: ScalaSparkFlexEtlJobProps,
  initializer: @AwsCdkDsl ScalaSparkFlexEtlJob.() -> Unit = {},
): ScalaSparkFlexEtlJob = ScalaSparkFlexEtlJob(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildScalaSparkFlexEtlJob(id: String, initializer: @AwsCdkDsl ScalaSparkFlexEtlJob.Builder.() -> Unit = {}): ScalaSparkFlexEtlJob = ScalaSparkFlexEtlJob.Builder.create(this, id).apply(initializer).build()
