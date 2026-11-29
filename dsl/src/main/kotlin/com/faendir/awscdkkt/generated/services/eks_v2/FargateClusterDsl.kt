package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.FargateCluster
import software.amazon.awscdk.services.eks_v2.FargateClusterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.fargateCluster(
  id: String,
  props: FargateClusterProps,
  initializer: @AwsCdkDsl FargateCluster.() -> Unit = {},
): FargateCluster = FargateCluster(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildFargateCluster(id: String, initializer: @AwsCdkDsl FargateCluster.Builder.() -> Unit = {}): FargateCluster = FargateCluster.Builder.create(this, id).apply(initializer).build()
