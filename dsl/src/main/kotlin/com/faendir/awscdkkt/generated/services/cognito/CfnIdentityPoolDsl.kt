package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.CfnIdentityPool
import software.amazon.awscdk.services.cognito.CfnIdentityPoolProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIdentityPool(
  id: String,
  props: CfnIdentityPoolProps,
  initializer: @AwsCdkDsl CfnIdentityPool.() -> Unit = {},
): CfnIdentityPool = CfnIdentityPool(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIdentityPool(id: String, initializer: @AwsCdkDsl CfnIdentityPool.Builder.() -> Unit = {}): CfnIdentityPool = CfnIdentityPool.Builder.create(this, id).apply(initializer).build()
