package com.faendir.awscdkkt.generated.services.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.logs.LogGroup
import software.amazon.awscdk.services.logs.LogGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.logGroup(id: String, initializer: @AwsCdkDsl LogGroup.() -> Unit = {}): LogGroup = LogGroup(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.logGroup(
  id: String,
  props: LogGroupProps,
  initializer: @AwsCdkDsl LogGroup.() -> Unit = {},
): LogGroup = LogGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildLogGroup(id: String, initializer: @AwsCdkDsl LogGroup.Builder.() -> Unit = {}): LogGroup = LogGroup.Builder.create(this, id).apply(initializer).build()
