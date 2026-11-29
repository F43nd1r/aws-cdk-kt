package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.OidcProviderNative
import software.amazon.awscdk.services.eks_v2.OidcProviderNativeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.oidcProviderNative(
  id: String,
  props: OidcProviderNativeProps,
  initializer: @AwsCdkDsl OidcProviderNative.() -> Unit = {},
): OidcProviderNative = OidcProviderNative(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildOidcProviderNative(id: String, initializer: @AwsCdkDsl OidcProviderNative.Builder.() -> Unit = {}): OidcProviderNative = OidcProviderNative.Builder.create(this, id).apply(initializer).build()
