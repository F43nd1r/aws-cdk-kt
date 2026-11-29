package com.faendir.awscdkkt.generated.services.amplifyuibuilder

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.amplifyuibuilder.CfnComponent
import software.amazon.awscdk.services.amplifyuibuilder.CfnComponentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnComponent(id: String, initializer: @AwsCdkDsl CfnComponent.() -> Unit = {}): CfnComponent = CfnComponent(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnComponent(
  id: String,
  props: CfnComponentProps,
  initializer: @AwsCdkDsl CfnComponent.() -> Unit = {},
): CfnComponent = CfnComponent(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnComponent(id: String, initializer: @AwsCdkDsl CfnComponent.Builder.() -> Unit = {}): CfnComponent = CfnComponent.Builder.create(this, id).apply(initializer).build()
