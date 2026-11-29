package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.CfnIdentityProviderConfig
import software.amazon.awscdk.services.eks_v2.CfnIdentityProviderConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIdentityProviderConfig(
  id: String,
  props: CfnIdentityProviderConfigProps,
  initializer: @AwsCdkDsl CfnIdentityProviderConfig.() -> Unit = {},
): CfnIdentityProviderConfig = CfnIdentityProviderConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIdentityProviderConfig(id: String, initializer: @AwsCdkDsl CfnIdentityProviderConfig.Builder.() -> Unit = {}): CfnIdentityProviderConfig = CfnIdentityProviderConfig.Builder.create(this, id).apply(initializer).build()
