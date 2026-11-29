package com.faendir.awscdkkt.generated.services.appmesh

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appmesh.VirtualRouter
import software.amazon.awscdk.services.appmesh.VirtualRouterProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.virtualRouter(
  id: String,
  props: VirtualRouterProps,
  initializer: @AwsCdkDsl VirtualRouter.() -> Unit = {},
): VirtualRouter = VirtualRouter(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildVirtualRouter(id: String, initializer: @AwsCdkDsl VirtualRouter.Builder.() -> Unit = {}): VirtualRouter = VirtualRouter.Builder.create(this, id).apply(initializer).build()
