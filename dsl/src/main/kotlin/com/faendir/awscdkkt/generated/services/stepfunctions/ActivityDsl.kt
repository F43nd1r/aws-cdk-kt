package com.faendir.awscdkkt.generated.services.stepfunctions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.stepfunctions.Activity
import software.amazon.awscdk.services.stepfunctions.ActivityProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.activity(id: String, initializer: @AwsCdkDsl Activity.() -> Unit = {}): Activity = Activity(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.activity(
  id: String,
  props: ActivityProps,
  initializer: @AwsCdkDsl Activity.() -> Unit = {},
): Activity = Activity(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildActivity(id: String, initializer: @AwsCdkDsl Activity.Builder.() -> Unit = {}): Activity = Activity.Builder.create(this, id).apply(initializer).build()
