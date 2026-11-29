package com.faendir.awscdkkt.generated.services.servicecatalog

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.servicecatalog.CfnLaunchNotificationConstraint
import software.amazon.awscdk.services.servicecatalog.CfnLaunchNotificationConstraintProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLaunchNotificationConstraint(
  id: String,
  props: CfnLaunchNotificationConstraintProps,
  initializer: @AwsCdkDsl CfnLaunchNotificationConstraint.() -> Unit = {},
): CfnLaunchNotificationConstraint = CfnLaunchNotificationConstraint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLaunchNotificationConstraint(id: String, initializer: @AwsCdkDsl CfnLaunchNotificationConstraint.Builder.() -> Unit = {}): CfnLaunchNotificationConstraint = CfnLaunchNotificationConstraint.Builder.create(this, id).apply(initializer).build()
