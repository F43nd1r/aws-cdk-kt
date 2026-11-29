package com.faendir.awscdkkt.generated.services.neptune

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.neptune.CfnGlobalCluster
import software.amazon.awscdk.services.neptune.CfnGlobalClusterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnGlobalCluster(id: String, initializer: @AwsCdkDsl CfnGlobalCluster.() -> Unit = {}): CfnGlobalCluster = CfnGlobalCluster(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnGlobalCluster(
  id: String,
  props: CfnGlobalClusterProps,
  initializer: @AwsCdkDsl CfnGlobalCluster.() -> Unit = {},
): CfnGlobalCluster = CfnGlobalCluster(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnGlobalCluster(id: String, initializer: @AwsCdkDsl CfnGlobalCluster.Builder.() -> Unit = {}): CfnGlobalCluster = CfnGlobalCluster.Builder.create(this, id).apply(initializer).build()
