package com.faendir.awscdkkt.generated.services.mediatailor

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediatailor.CfnFunction
import software.amazon.awscdk.services.mediatailor.CfnFunctionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFunction(
  id: String,
  props: CfnFunctionProps,
  initializer: @AwsCdkDsl CfnFunction.() -> Unit = {},
): CfnFunction = CfnFunction(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFunction(id: String, initializer: @AwsCdkDsl CfnFunction.Builder.() -> Unit = {}): CfnFunction = CfnFunction.Builder.create(this, id).apply(initializer).build()
