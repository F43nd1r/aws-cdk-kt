package com.faendir.awscdkkt.generated.services.backup

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.backup.CfnBackupAccessPoint
import software.amazon.awscdk.services.backup.CfnBackupAccessPointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnBackupAccessPoint(
  id: String,
  props: CfnBackupAccessPointProps,
  initializer: @AwsCdkDsl CfnBackupAccessPoint.() -> Unit = {},
): CfnBackupAccessPoint = CfnBackupAccessPoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnBackupAccessPoint(id: String, initializer: @AwsCdkDsl CfnBackupAccessPoint.Builder.() -> Unit = {}): CfnBackupAccessPoint = CfnBackupAccessPoint.Builder.create(this, id).apply(initializer).build()
