package com.faendir.awscdkkt.generated.services.directconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.directconnect.CfnResiliencyGroup
import software.amazon.awscdk.services.directconnect.CfnResiliencyGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResiliencyGroup(
  id: String,
  props: CfnResiliencyGroupProps,
  initializer: @AwsCdkDsl CfnResiliencyGroup.() -> Unit = {},
): CfnResiliencyGroup = CfnResiliencyGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnResiliencyGroup(id: String, initializer: @AwsCdkDsl CfnResiliencyGroup.Builder.() -> Unit = {}): CfnResiliencyGroup = CfnResiliencyGroup.Builder.create(this, id).apply(initializer).build()
