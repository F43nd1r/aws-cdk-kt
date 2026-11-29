package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnIPv4Pool
import software.amazon.awscdk.services.ec2.CfnIPv4PoolProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIPv4Pool(id: String, initializer: @AwsCdkDsl CfnIPv4Pool.() -> Unit = {}): CfnIPv4Pool = CfnIPv4Pool(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIPv4Pool(
  id: String,
  props: CfnIPv4PoolProps,
  initializer: @AwsCdkDsl CfnIPv4Pool.() -> Unit = {},
): CfnIPv4Pool = CfnIPv4Pool(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIPv4Pool(id: String, initializer: @AwsCdkDsl CfnIPv4Pool.Builder.() -> Unit = {}): CfnIPv4Pool = CfnIPv4Pool.Builder.create(this, id).apply(initializer).build()
