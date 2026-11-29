package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.PythonShellJob
import software.amazon.awscdk.services.glue.PythonShellJobProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.pythonShellJob(
  id: String,
  props: PythonShellJobProps,
  initializer: @AwsCdkDsl PythonShellJob.() -> Unit = {},
): PythonShellJob = PythonShellJob(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildPythonShellJob(id: String, initializer: @AwsCdkDsl PythonShellJob.Builder.() -> Unit = {}): PythonShellJob = PythonShellJob.Builder.create(this, id).apply(initializer).build()
