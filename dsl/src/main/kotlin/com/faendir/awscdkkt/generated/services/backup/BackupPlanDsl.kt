package com.faendir.awscdkkt.generated.services.backup

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.backup.BackupPlan
import software.amazon.awscdk.services.backup.BackupPlanProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.backupPlan(id: String, initializer: @AwsCdkDsl BackupPlan.() -> Unit = {}): BackupPlan = BackupPlan(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.backupPlan(
  id: String,
  props: BackupPlanProps,
  initializer: @AwsCdkDsl BackupPlan.() -> Unit = {},
): BackupPlan = BackupPlan(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildBackupPlan(id: String, initializer: @AwsCdkDsl BackupPlan.Builder.() -> Unit = {}): BackupPlan = BackupPlan.Builder.create(this, id).apply(initializer).build()
