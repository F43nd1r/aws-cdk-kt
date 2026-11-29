package com.faendir.awscdkkt.generated.services.connect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.connect.CfnDataTableRecord
import software.amazon.awscdk.services.connect.CfnDataTableRecordProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDataTableRecord(
  id: String,
  props: CfnDataTableRecordProps,
  initializer: @AwsCdkDsl CfnDataTableRecord.() -> Unit = {},
): CfnDataTableRecord = CfnDataTableRecord(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDataTableRecord(id: String, initializer: @AwsCdkDsl CfnDataTableRecord.Builder.() -> Unit = {}): CfnDataTableRecord = CfnDataTableRecord.Builder.create(this, id).apply(initializer).build()
