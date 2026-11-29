package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnAlarm
import software.amazon.awscdk.services.cloudwatch.CfnAlarmProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAlarm(id: String, initializer: @AwsCdkDsl CfnAlarm.() -> Unit = {}): CfnAlarm = CfnAlarm(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAlarm(
  id: String,
  props: CfnAlarmProps,
  initializer: @AwsCdkDsl CfnAlarm.() -> Unit = {},
): CfnAlarm = CfnAlarm(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAlarm(id: String, initializer: @AwsCdkDsl CfnAlarm.Builder.() -> Unit = {}): CfnAlarm = CfnAlarm.Builder.create(this, id).apply(initializer).build()
