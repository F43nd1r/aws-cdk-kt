package com.faendir.awscdkkt.generated.services.fsx

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.fsx.CfnBackup
import software.amazon.awscdk.services.fsx.CfnBackupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBackup(id: String, initializer: @AwsCdkDsl CfnBackup.() -> Unit = {}): CfnBackup = CfnBackup(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBackup(
  id: String,
  props: CfnBackupProps,
  initializer: @AwsCdkDsl CfnBackup.() -> Unit = {},
): CfnBackup = CfnBackup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnBackup(id: String, initializer: @AwsCdkDsl CfnBackup.Builder.() -> Unit = {}): CfnBackup = CfnBackup.Builder.create(this, id).apply(initializer).build()
