package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.Workflow
import software.amazon.awscdk.services.glue.WorkflowProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.workflow(id: String, initializer: @AwsCdkDsl Workflow.() -> Unit = {}): Workflow = Workflow(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.workflow(
  id: String,
  props: WorkflowProps,
  initializer: @AwsCdkDsl Workflow.() -> Unit = {},
): Workflow = Workflow(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildWorkflow(id: String, initializer: @AwsCdkDsl Workflow.Builder.() -> Unit = {}): Workflow = Workflow.Builder.create(this, id).apply(initializer).build()
