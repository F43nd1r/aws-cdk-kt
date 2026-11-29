package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnOmniDashboard
import software.amazon.awscdk.services.cloudwatch.CfnOmniDashboardProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOmniDashboard(
  id: String,
  props: CfnOmniDashboardProps,
  initializer: @AwsCdkDsl CfnOmniDashboard.() -> Unit = {},
): CfnOmniDashboard = CfnOmniDashboard(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnOmniDashboard(id: String, initializer: @AwsCdkDsl CfnOmniDashboard.Builder.() -> Unit = {}): CfnOmniDashboard = CfnOmniDashboard.Builder.create(this, id).apply(initializer).build()
