package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.CfnOIDCProvider
import software.amazon.awscdk.services.iam.CfnOIDCProviderProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOIDCProvider(id: String, initializer: @AwsCdkDsl CfnOIDCProvider.() -> Unit = {}): CfnOIDCProvider = CfnOIDCProvider(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOIDCProvider(
  id: String,
  props: CfnOIDCProviderProps,
  initializer: @AwsCdkDsl CfnOIDCProvider.() -> Unit = {},
): CfnOIDCProvider = CfnOIDCProvider(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnOIDCProvider(id: String, initializer: @AwsCdkDsl CfnOIDCProvider.Builder.() -> Unit = {}): CfnOIDCProvider = CfnOIDCProvider.Builder.create(this, id).apply(initializer).build()
