package com.faendir.awscdkkt.generated.services.appmesh

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appmesh.CfnVirtualService
import software.amazon.awscdk.services.appmesh.CfnVirtualServiceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVirtualService(
  id: String,
  props: CfnVirtualServiceProps,
  initializer: @AwsCdkDsl CfnVirtualService.() -> Unit = {},
): CfnVirtualService = CfnVirtualService(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVirtualService(id: String, initializer: @AwsCdkDsl CfnVirtualService.Builder.() -> Unit = {}): CfnVirtualService = CfnVirtualService.Builder.create(this, id).apply(initializer).build()
