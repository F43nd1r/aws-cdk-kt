package com.faendir.awscdkkt.generated.services.msk

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.msk.CfnServerlessCluster
import software.amazon.awscdk.services.msk.CfnServerlessClusterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnServerlessCluster(
  id: String,
  props: CfnServerlessClusterProps,
  initializer: @AwsCdkDsl CfnServerlessCluster.() -> Unit = {},
): CfnServerlessCluster = CfnServerlessCluster(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnServerlessCluster(id: String, initializer: @AwsCdkDsl CfnServerlessCluster.Builder.() -> Unit = {}): CfnServerlessCluster = CfnServerlessCluster.Builder.create(this, id).apply(initializer).build()
