package com.faendir.awscdkkt.generated.services.medialive

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.medialive.CfnInput
import software.amazon.awscdk.services.medialive.CfnInputProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInput(id: String, initializer: @AwsCdkDsl CfnInput.() -> Unit = {}): CfnInput = CfnInput(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInput(
  id: String,
  props: CfnInputProps,
  initializer: @AwsCdkDsl CfnInput.() -> Unit = {},
): CfnInput = CfnInput(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnInput(id: String, initializer: @AwsCdkDsl CfnInput.Builder.() -> Unit = {}): CfnInput = CfnInput.Builder.create(this, id).apply(initializer).build()
