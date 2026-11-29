package com.faendir.awscdkkt.generated.services.timestream

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.timestream.CfnDatabase
import software.amazon.awscdk.services.timestream.CfnDatabaseProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDatabase(id: String, initializer: @AwsCdkDsl CfnDatabase.() -> Unit = {}): CfnDatabase = CfnDatabase(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDatabase(
  id: String,
  props: CfnDatabaseProps,
  initializer: @AwsCdkDsl CfnDatabase.() -> Unit = {},
): CfnDatabase = CfnDatabase(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDatabase(id: String, initializer: @AwsCdkDsl CfnDatabase.Builder.() -> Unit = {}): CfnDatabase = CfnDatabase.Builder.create(this, id).apply(initializer).build()
