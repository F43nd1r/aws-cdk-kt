package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnAlert
import software.amazon.awscdk.services.cloudwatch.CfnAlertProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAlert(
  id: String,
  props: CfnAlertProps,
  initializer: @AwsCdkDsl CfnAlert.() -> Unit = {},
): CfnAlert = CfnAlert(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAlert(id: String, initializer: @AwsCdkDsl CfnAlert.Builder.() -> Unit = {}): CfnAlert = CfnAlert.Builder.create(this, id).apply(initializer).build()
