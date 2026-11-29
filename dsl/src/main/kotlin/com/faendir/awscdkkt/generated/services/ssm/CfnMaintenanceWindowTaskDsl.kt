package com.faendir.awscdkkt.generated.services.ssm

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ssm.CfnMaintenanceWindowTask
import software.amazon.awscdk.services.ssm.CfnMaintenanceWindowTaskProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnMaintenanceWindowTask(
  id: String,
  props: CfnMaintenanceWindowTaskProps,
  initializer: @AwsCdkDsl CfnMaintenanceWindowTask.() -> Unit = {},
): CfnMaintenanceWindowTask = CfnMaintenanceWindowTask(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnMaintenanceWindowTask(id: String, initializer: @AwsCdkDsl CfnMaintenanceWindowTask.Builder.() -> Unit = {}): CfnMaintenanceWindowTask = CfnMaintenanceWindowTask.Builder.create(this, id).apply(initializer).build()
