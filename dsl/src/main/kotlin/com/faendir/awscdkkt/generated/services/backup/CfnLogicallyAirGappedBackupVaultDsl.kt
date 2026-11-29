package com.faendir.awscdkkt.generated.services.backup

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.backup.CfnLogicallyAirGappedBackupVault
import software.amazon.awscdk.services.backup.CfnLogicallyAirGappedBackupVaultProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLogicallyAirGappedBackupVault(
  id: String,
  props: CfnLogicallyAirGappedBackupVaultProps,
  initializer: @AwsCdkDsl CfnLogicallyAirGappedBackupVault.() -> Unit = {},
): CfnLogicallyAirGappedBackupVault = CfnLogicallyAirGappedBackupVault(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLogicallyAirGappedBackupVault(id: String, initializer: @AwsCdkDsl CfnLogicallyAirGappedBackupVault.Builder.() -> Unit = {}): CfnLogicallyAirGappedBackupVault = CfnLogicallyAirGappedBackupVault.Builder.create(this, id).apply(initializer).build()
