package com.faendir.awscdkkt.generated.services.quicksight

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.quicksight.CfnAssignment
import software.amazon.awscdk.services.quicksight.CfnAssignmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAssignment(
  id: String,
  props: CfnAssignmentProps,
  initializer: @AwsCdkDsl CfnAssignment.() -> Unit = {},
): CfnAssignment = CfnAssignment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAssignment(id: String, initializer: @AwsCdkDsl CfnAssignment.Builder.() -> Unit = {}): CfnAssignment = CfnAssignment.Builder.create(this, id).apply(initializer).build()
