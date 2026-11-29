package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.Nodegroup
import software.amazon.awscdk.services.eks_v2.NodegroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.nodegroup(
  id: String,
  props: NodegroupProps,
  initializer: @AwsCdkDsl Nodegroup.() -> Unit = {},
): Nodegroup = Nodegroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildNodegroup(id: String, initializer: @AwsCdkDsl Nodegroup.Builder.() -> Unit = {}): Nodegroup = Nodegroup.Builder.create(this, id).apply(initializer).build()
