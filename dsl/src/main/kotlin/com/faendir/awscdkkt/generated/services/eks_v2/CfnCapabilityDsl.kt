package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.CfnCapability
import software.amazon.awscdk.services.eks_v2.CfnCapabilityProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCapability(
  id: String,
  props: CfnCapabilityProps,
  initializer: @AwsCdkDsl CfnCapability.() -> Unit = {},
): CfnCapability = CfnCapability(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCapability(id: String, initializer: @AwsCdkDsl CfnCapability.Builder.() -> Unit = {}): CfnCapability = CfnCapability.Builder.create(this, id).apply(initializer).build()
