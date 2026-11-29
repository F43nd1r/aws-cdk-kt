package com.faendir.awscdkkt.generated.services.rds

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.rds.ServerlessCluster
import software.amazon.awscdk.services.rds.ServerlessClusterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.serverlessCluster(
  id: String,
  props: ServerlessClusterProps,
  initializer: @AwsCdkDsl ServerlessCluster.() -> Unit = {},
): ServerlessCluster = ServerlessCluster(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildServerlessCluster(id: String, initializer: @AwsCdkDsl ServerlessCluster.Builder.() -> Unit = {}): ServerlessCluster = ServerlessCluster.Builder.create(this, id).apply(initializer).build()
