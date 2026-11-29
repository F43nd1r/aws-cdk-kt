package com.faendir.awscdkkt.generated.services.rds

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.rds.DatabaseCluster
import software.amazon.awscdk.services.rds.DatabaseClusterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.databaseCluster(
  id: String,
  props: DatabaseClusterProps,
  initializer: @AwsCdkDsl DatabaseCluster.() -> Unit = {},
): DatabaseCluster = DatabaseCluster(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildDatabaseCluster(id: String, initializer: @AwsCdkDsl DatabaseCluster.Builder.() -> Unit = {}): DatabaseCluster = DatabaseCluster.Builder.create(this, id).apply(initializer).build()
