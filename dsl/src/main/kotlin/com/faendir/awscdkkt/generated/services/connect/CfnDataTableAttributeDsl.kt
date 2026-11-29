package com.faendir.awscdkkt.generated.services.connect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.connect.CfnDataTableAttribute
import software.amazon.awscdk.services.connect.CfnDataTableAttributeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDataTableAttribute(
  id: String,
  props: CfnDataTableAttributeProps,
  initializer: @AwsCdkDsl CfnDataTableAttribute.() -> Unit = {},
): CfnDataTableAttribute = CfnDataTableAttribute(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDataTableAttribute(id: String, initializer: @AwsCdkDsl CfnDataTableAttribute.Builder.() -> Unit = {}): CfnDataTableAttribute = CfnDataTableAttribute.Builder.create(this, id).apply(initializer).build()
