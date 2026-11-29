package com.faendir.awscdkkt.generated.services.timestream

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.timestream.CfnInfluxDBBackup
import software.amazon.awscdk.services.timestream.CfnInfluxDBBackupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInfluxDBBackup(
  id: String,
  props: CfnInfluxDBBackupProps,
  initializer: @AwsCdkDsl CfnInfluxDBBackup.() -> Unit = {},
): CfnInfluxDBBackup = CfnInfluxDBBackup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnInfluxDBBackup(id: String, initializer: @AwsCdkDsl CfnInfluxDBBackup.Builder.() -> Unit = {}): CfnInfluxDBBackup = CfnInfluxDBBackup.Builder.create(this, id).apply(initializer).build()
