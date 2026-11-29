package com.faendir.awscdkkt.generated.services.cleanrooms

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cleanrooms.CfnIntermediateTable
import software.amazon.awscdk.services.cleanrooms.CfnIntermediateTableProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIntermediateTable(
  id: String,
  props: CfnIntermediateTableProps,
  initializer: @AwsCdkDsl CfnIntermediateTable.() -> Unit = {},
): CfnIntermediateTable = CfnIntermediateTable(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIntermediateTable(id: String, initializer: @AwsCdkDsl CfnIntermediateTable.Builder.() -> Unit = {}): CfnIntermediateTable = CfnIntermediateTable.Builder.create(this, id).apply(initializer).build()
