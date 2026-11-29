package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.OidcProviderNative
import software.amazon.awscdk.services.iam.OidcProviderNativeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.oidcProviderNative(
  id: String,
  props: OidcProviderNativeProps,
  initializer: @AwsCdkDsl OidcProviderNative.() -> Unit = {},
): OidcProviderNative = OidcProviderNative(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildOidcProviderNative(id: String, initializer: @AwsCdkDsl OidcProviderNative.Builder.() -> Unit = {}): OidcProviderNative = OidcProviderNative.Builder.create(this, id).apply(initializer).build()
