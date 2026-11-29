package com.faendir.awscdkkt.generated.services.deadline

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.deadline.CfnFarm
import software.amazon.awscdk.services.deadline.CfnFarmProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFarm(
  id: String,
  props: CfnFarmProps,
  initializer: @AwsCdkDsl CfnFarm.() -> Unit = {},
): CfnFarm = CfnFarm(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFarm(id: String, initializer: @AwsCdkDsl CfnFarm.Builder.() -> Unit = {}): CfnFarm = CfnFarm.Builder.create(this, id).apply(initializer).build()
