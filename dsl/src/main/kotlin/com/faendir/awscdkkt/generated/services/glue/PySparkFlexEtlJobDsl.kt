package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.PySparkFlexEtlJob
import software.amazon.awscdk.services.glue.PySparkFlexEtlJobProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.pySparkFlexEtlJob(
  id: String,
  props: PySparkFlexEtlJobProps,
  initializer: @AwsCdkDsl PySparkFlexEtlJob.() -> Unit = {},
): PySparkFlexEtlJob = PySparkFlexEtlJob(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildPySparkFlexEtlJob(id: String, initializer: @AwsCdkDsl PySparkFlexEtlJob.Builder.() -> Unit = {}): PySparkFlexEtlJob = PySparkFlexEtlJob.Builder.create(this, id).apply(initializer).build()
