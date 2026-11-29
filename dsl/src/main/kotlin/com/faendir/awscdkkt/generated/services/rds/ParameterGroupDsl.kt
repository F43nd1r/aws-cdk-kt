package com.faendir.awscdkkt.generated.services.rds

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.rds.ParameterGroup
import software.amazon.awscdk.services.rds.ParameterGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.parameterGroup(
  id: String,
  props: ParameterGroupProps,
  initializer: @AwsCdkDsl ParameterGroup.() -> Unit = {},
): ParameterGroup = ParameterGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildParameterGroup(id: String, initializer: @AwsCdkDsl ParameterGroup.Builder.() -> Unit = {}): ParameterGroup = ParameterGroup.Builder.create(this, id).apply(initializer).build()
