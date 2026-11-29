package com.faendir.awscdkkt.generated.services.cloudtrail

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudtrail.CfnDashboard
import software.amazon.awscdk.services.cloudtrail.CfnDashboardProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDashboard(id: String, initializer: @AwsCdkDsl CfnDashboard.() -> Unit = {}): CfnDashboard = CfnDashboard(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDashboard(
  id: String,
  props: CfnDashboardProps,
  initializer: @AwsCdkDsl CfnDashboard.() -> Unit = {},
): CfnDashboard = CfnDashboard(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDashboard(id: String, initializer: @AwsCdkDsl CfnDashboard.Builder.() -> Unit = {}): CfnDashboard = CfnDashboard.Builder.create(this, id).apply(initializer).build()
