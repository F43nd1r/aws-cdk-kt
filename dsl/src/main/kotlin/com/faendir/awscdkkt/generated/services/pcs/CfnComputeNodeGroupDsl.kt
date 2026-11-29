package com.faendir.awscdkkt.generated.services.pcs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pcs.CfnComputeNodeGroup
import software.amazon.awscdk.services.pcs.CfnComputeNodeGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnComputeNodeGroup(
  id: String,
  props: CfnComputeNodeGroupProps,
  initializer: @AwsCdkDsl CfnComputeNodeGroup.() -> Unit = {},
): CfnComputeNodeGroup = CfnComputeNodeGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnComputeNodeGroup(id: String, initializer: @AwsCdkDsl CfnComputeNodeGroup.Builder.() -> Unit = {}): CfnComputeNodeGroup = CfnComputeNodeGroup.Builder.create(this, id).apply(initializer).build()
