package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.ExternalTable
import software.amazon.awscdk.services.glue.ExternalTableProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.externalTable(
  id: String,
  props: ExternalTableProps,
  initializer: @AwsCdkDsl ExternalTable.() -> Unit = {},
): ExternalTable = ExternalTable(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildExternalTable(id: String, initializer: @AwsCdkDsl ExternalTable.Builder.() -> Unit = {}): ExternalTable = ExternalTable.Builder.create(this, id).apply(initializer).build()
