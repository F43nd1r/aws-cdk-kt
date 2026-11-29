package com.faendir.awscdkkt.generated.services.scheduler

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.scheduler.CfnScheduleGroup
import software.amazon.awscdk.services.scheduler.CfnScheduleGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnScheduleGroup(id: String, initializer: @AwsCdkDsl CfnScheduleGroup.() -> Unit = {}): CfnScheduleGroup = CfnScheduleGroup(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnScheduleGroup(
  id: String,
  props: CfnScheduleGroupProps,
  initializer: @AwsCdkDsl CfnScheduleGroup.() -> Unit = {},
): CfnScheduleGroup = CfnScheduleGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnScheduleGroup(id: String, initializer: @AwsCdkDsl CfnScheduleGroup.Builder.() -> Unit = {}): CfnScheduleGroup = CfnScheduleGroup.Builder.create(this, id).apply(initializer).build()
