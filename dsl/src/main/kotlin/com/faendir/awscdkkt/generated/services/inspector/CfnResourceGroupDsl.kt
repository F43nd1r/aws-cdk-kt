package com.faendir.awscdkkt.generated.services.inspector

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.inspector.CfnResourceGroup
import software.amazon.awscdk.services.inspector.CfnResourceGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResourceGroup(
  id: String,
  props: CfnResourceGroupProps,
  initializer: @AwsCdkDsl CfnResourceGroup.() -> Unit = {},
): CfnResourceGroup = CfnResourceGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnResourceGroup(id: String, initializer: @AwsCdkDsl CfnResourceGroup.Builder.() -> Unit = {}): CfnResourceGroup = CfnResourceGroup.Builder.create(this, id).apply(initializer).build()
