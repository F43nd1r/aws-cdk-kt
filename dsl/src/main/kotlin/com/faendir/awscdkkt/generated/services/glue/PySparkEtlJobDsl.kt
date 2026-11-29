package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.PySparkEtlJob
import software.amazon.awscdk.services.glue.PySparkEtlJobProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.pySparkEtlJob(
  id: String,
  props: PySparkEtlJobProps,
  initializer: @AwsCdkDsl PySparkEtlJob.() -> Unit = {},
): PySparkEtlJob = PySparkEtlJob(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildPySparkEtlJob(id: String, initializer: @AwsCdkDsl PySparkEtlJob.Builder.() -> Unit = {}): PySparkEtlJob = PySparkEtlJob.Builder.create(this, id).apply(initializer).build()
