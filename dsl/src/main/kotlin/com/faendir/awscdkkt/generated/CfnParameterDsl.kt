package com.faendir.awscdkkt.generated

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.CfnParameter
import software.amazon.awscdk.CfnParameterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnParameter(id: String, initializer: @AwsCdkDsl CfnParameter.() -> Unit = {}): CfnParameter = CfnParameter(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnParameter(
  id: String,
  props: CfnParameterProps,
  initializer: @AwsCdkDsl CfnParameter.() -> Unit = {},
): CfnParameter = CfnParameter(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnParameter(id: String, initializer: @AwsCdkDsl CfnParameter.Builder.() -> Unit = {}): CfnParameter = CfnParameter.Builder.create(this, id).apply(initializer).build()
