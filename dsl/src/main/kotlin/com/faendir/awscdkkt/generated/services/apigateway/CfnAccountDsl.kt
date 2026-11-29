package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.CfnAccount
import software.amazon.awscdk.services.apigateway.CfnAccountProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAccount(id: String, initializer: @AwsCdkDsl CfnAccount.() -> Unit = {}): CfnAccount = CfnAccount(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAccount(
  id: String,
  props: CfnAccountProps,
  initializer: @AwsCdkDsl CfnAccount.() -> Unit = {},
): CfnAccount = CfnAccount(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAccount(id: String, initializer: @AwsCdkDsl CfnAccount.Builder.() -> Unit = {}): CfnAccount = CfnAccount.Builder.create(this, id).apply(initializer).build()
