package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.CfnAddon
import software.amazon.awscdk.services.eks_v2.CfnAddonProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAddon(
  id: String,
  props: CfnAddonProps,
  initializer: @AwsCdkDsl CfnAddon.() -> Unit = {},
): CfnAddon = CfnAddon(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAddon(id: String, initializer: @AwsCdkDsl CfnAddon.Builder.() -> Unit = {}): CfnAddon = CfnAddon.Builder.create(this, id).apply(initializer).build()
