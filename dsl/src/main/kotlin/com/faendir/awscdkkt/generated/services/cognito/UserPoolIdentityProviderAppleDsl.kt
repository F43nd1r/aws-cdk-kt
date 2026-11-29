package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.UserPoolIdentityProviderApple
import software.amazon.awscdk.services.cognito.UserPoolIdentityProviderAppleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.userPoolIdentityProviderApple(
  id: String,
  props: UserPoolIdentityProviderAppleProps,
  initializer: @AwsCdkDsl UserPoolIdentityProviderApple.() -> Unit = {},
): UserPoolIdentityProviderApple = UserPoolIdentityProviderApple(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildUserPoolIdentityProviderApple(id: String, initializer: @AwsCdkDsl UserPoolIdentityProviderApple.Builder.() -> Unit = {}): UserPoolIdentityProviderApple = UserPoolIdentityProviderApple.Builder.create(this, id).apply(initializer).build()
