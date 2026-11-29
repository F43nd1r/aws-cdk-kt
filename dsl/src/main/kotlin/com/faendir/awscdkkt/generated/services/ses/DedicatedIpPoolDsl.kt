package com.faendir.awscdkkt.generated.services.ses

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ses.DedicatedIpPool
import software.amazon.awscdk.services.ses.DedicatedIpPoolProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.dedicatedIpPool(id: String, initializer: @AwsCdkDsl DedicatedIpPool.() -> Unit = {}): DedicatedIpPool = DedicatedIpPool(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.dedicatedIpPool(
  id: String,
  props: DedicatedIpPoolProps,
  initializer: @AwsCdkDsl DedicatedIpPool.() -> Unit = {},
): DedicatedIpPool = DedicatedIpPool(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildDedicatedIpPool(id: String, initializer: @AwsCdkDsl DedicatedIpPool.Builder.() -> Unit = {}): DedicatedIpPool = DedicatedIpPool.Builder.create(this, id).apply(initializer).build()
