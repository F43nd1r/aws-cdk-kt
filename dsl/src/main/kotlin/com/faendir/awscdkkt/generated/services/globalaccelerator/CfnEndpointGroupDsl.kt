package com.faendir.awscdkkt.generated.services.globalaccelerator

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.globalaccelerator.CfnEndpointGroup
import software.amazon.awscdk.services.globalaccelerator.CfnEndpointGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEndpointGroup(
  id: String,
  props: CfnEndpointGroupProps,
  initializer: @AwsCdkDsl CfnEndpointGroup.() -> Unit = {},
): CfnEndpointGroup = CfnEndpointGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEndpointGroup(id: String, initializer: @AwsCdkDsl CfnEndpointGroup.Builder.() -> Unit = {}): CfnEndpointGroup = CfnEndpointGroup.Builder.create(this, id).apply(initializer).build()
