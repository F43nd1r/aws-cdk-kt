package com.faendir.awscdkkt.generated.services.msk

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.msk.CfnClusterPolicy
import software.amazon.awscdk.services.msk.CfnClusterPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnClusterPolicy(
  id: String,
  props: CfnClusterPolicyProps,
  initializer: @AwsCdkDsl CfnClusterPolicy.() -> Unit = {},
): CfnClusterPolicy = CfnClusterPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnClusterPolicy(id: String, initializer: @AwsCdkDsl CfnClusterPolicy.Builder.() -> Unit = {}): CfnClusterPolicy = CfnClusterPolicy.Builder.create(this, id).apply(initializer).build()
