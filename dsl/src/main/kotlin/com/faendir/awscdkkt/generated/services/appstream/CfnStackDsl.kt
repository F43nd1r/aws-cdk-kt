package com.faendir.awscdkkt.generated.services.appstream

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appstream.CfnStack
import software.amazon.awscdk.services.appstream.CfnStackProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnStack(id: String, initializer: @AwsCdkDsl CfnStack.() -> Unit = {}): CfnStack = CfnStack(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnStack(
  id: String,
  props: CfnStackProps,
  initializer: @AwsCdkDsl CfnStack.() -> Unit = {},
): CfnStack = CfnStack(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnStack(id: String, initializer: @AwsCdkDsl CfnStack.Builder.() -> Unit = {}): CfnStack = CfnStack.Builder.create(this, id).apply(initializer).build()
