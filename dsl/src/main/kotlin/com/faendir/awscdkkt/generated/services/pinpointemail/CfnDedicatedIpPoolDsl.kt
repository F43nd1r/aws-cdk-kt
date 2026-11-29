package com.faendir.awscdkkt.generated.services.pinpointemail

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pinpointemail.CfnDedicatedIpPool
import software.amazon.awscdk.services.pinpointemail.CfnDedicatedIpPoolProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDedicatedIpPool(id: String, initializer: @AwsCdkDsl CfnDedicatedIpPool.() -> Unit = {}): CfnDedicatedIpPool = CfnDedicatedIpPool(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDedicatedIpPool(
  id: String,
  props: CfnDedicatedIpPoolProps,
  initializer: @AwsCdkDsl CfnDedicatedIpPool.() -> Unit = {},
): CfnDedicatedIpPool = CfnDedicatedIpPool(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDedicatedIpPool(id: String, initializer: @AwsCdkDsl CfnDedicatedIpPool.Builder.() -> Unit = {}): CfnDedicatedIpPool = CfnDedicatedIpPool.Builder.create(this, id).apply(initializer).build()
