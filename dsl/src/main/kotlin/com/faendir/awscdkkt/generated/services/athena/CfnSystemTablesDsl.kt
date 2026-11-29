package com.faendir.awscdkkt.generated.services.athena

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.athena.CfnSystemTables
import software.amazon.awscdk.services.athena.CfnSystemTablesProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSystemTables(
  id: String,
  props: CfnSystemTablesProps,
  initializer: @AwsCdkDsl CfnSystemTables.() -> Unit = {},
): CfnSystemTables = CfnSystemTables(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSystemTables(id: String, initializer: @AwsCdkDsl CfnSystemTables.Builder.() -> Unit = {}): CfnSystemTables = CfnSystemTables.Builder.create(this, id).apply(initializer).build()
