package com.faendir.awscdkkt.generated.services.backup

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.backup.CfnBackupPlan
import software.amazon.awscdk.services.backup.CfnBackupPlanProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBackupPlan(
  id: String,
  props: CfnBackupPlanProps,
  initializer: @AwsCdkDsl CfnBackupPlan.() -> Unit = {},
): CfnBackupPlan = CfnBackupPlan(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnBackupPlan(id: String, initializer: @AwsCdkDsl CfnBackupPlan.Builder.() -> Unit = {}): CfnBackupPlan = CfnBackupPlan.Builder.create(this, id).apply(initializer).build()
