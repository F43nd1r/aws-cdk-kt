package com.faendir.awscdkkt.generated.services.neptune

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.neptune.CfnDBCluster
import software.amazon.awscdk.services.neptune.CfnDBClusterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDBCluster(id: String, initializer: @AwsCdkDsl CfnDBCluster.() -> Unit = {}): CfnDBCluster = CfnDBCluster(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDBCluster(
  id: String,
  props: CfnDBClusterProps,
  initializer: @AwsCdkDsl CfnDBCluster.() -> Unit = {},
): CfnDBCluster = CfnDBCluster(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDBCluster(id: String, initializer: @AwsCdkDsl CfnDBCluster.Builder.() -> Unit = {}): CfnDBCluster = CfnDBCluster.Builder.create(this, id).apply(initializer).build()
