package com.faendir.awscdkkt.generated.services.sso

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sso.CfnTrustedTokenIssuer
import software.amazon.awscdk.services.sso.CfnTrustedTokenIssuerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTrustedTokenIssuer(
  id: String,
  props: CfnTrustedTokenIssuerProps,
  initializer: @AwsCdkDsl CfnTrustedTokenIssuer.() -> Unit = {},
): CfnTrustedTokenIssuer = CfnTrustedTokenIssuer(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTrustedTokenIssuer(id: String, initializer: @AwsCdkDsl CfnTrustedTokenIssuer.Builder.() -> Unit = {}): CfnTrustedTokenIssuer = CfnTrustedTokenIssuer.Builder.create(this, id).apply(initializer).build()
