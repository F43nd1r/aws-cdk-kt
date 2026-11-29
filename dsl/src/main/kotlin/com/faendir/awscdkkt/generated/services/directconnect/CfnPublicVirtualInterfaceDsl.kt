package com.faendir.awscdkkt.generated.services.directconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.directconnect.CfnPublicVirtualInterface
import software.amazon.awscdk.services.directconnect.CfnPublicVirtualInterfaceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPublicVirtualInterface(
  id: String,
  props: CfnPublicVirtualInterfaceProps,
  initializer: @AwsCdkDsl CfnPublicVirtualInterface.() -> Unit = {},
): CfnPublicVirtualInterface = CfnPublicVirtualInterface(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPublicVirtualInterface(id: String, initializer: @AwsCdkDsl CfnPublicVirtualInterface.Builder.() -> Unit = {}): CfnPublicVirtualInterface = CfnPublicVirtualInterface.Builder.create(this, id).apply(initializer).build()
