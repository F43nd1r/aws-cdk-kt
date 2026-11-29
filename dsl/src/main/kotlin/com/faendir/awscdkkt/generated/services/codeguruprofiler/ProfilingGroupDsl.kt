package com.faendir.awscdkkt.generated.services.codeguruprofiler

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.codeguruprofiler.ProfilingGroup
import software.amazon.awscdk.services.codeguruprofiler.ProfilingGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.profilingGroup(id: String, initializer: @AwsCdkDsl ProfilingGroup.() -> Unit = {}): ProfilingGroup = ProfilingGroup(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.profilingGroup(
  id: String,
  props: ProfilingGroupProps,
  initializer: @AwsCdkDsl ProfilingGroup.() -> Unit = {},
): ProfilingGroup = ProfilingGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildProfilingGroup(id: String, initializer: @AwsCdkDsl ProfilingGroup.Builder.() -> Unit = {}): ProfilingGroup = ProfilingGroup.Builder.create(this, id).apply(initializer).build()
