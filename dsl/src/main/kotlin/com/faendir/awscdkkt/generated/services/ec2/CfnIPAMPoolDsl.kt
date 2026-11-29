package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnIPAMPool
import software.amazon.awscdk.services.ec2.CfnIPAMPoolProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIPAMPool(
  id: String,
  props: CfnIPAMPoolProps,
  initializer: @AwsCdkDsl CfnIPAMPool.() -> Unit = {},
): CfnIPAMPool = CfnIPAMPool(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIPAMPool(id: String, initializer: @AwsCdkDsl CfnIPAMPool.Builder.() -> Unit = {}): CfnIPAMPool = CfnIPAMPool.Builder.create(this, id).apply(initializer).build()
