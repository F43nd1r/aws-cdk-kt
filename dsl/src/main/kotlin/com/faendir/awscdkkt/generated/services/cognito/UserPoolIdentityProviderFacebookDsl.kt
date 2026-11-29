package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.UserPoolIdentityProviderFacebook
import software.amazon.awscdk.services.cognito.UserPoolIdentityProviderFacebookProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.userPoolIdentityProviderFacebook(
  id: String,
  props: UserPoolIdentityProviderFacebookProps,
  initializer: @AwsCdkDsl UserPoolIdentityProviderFacebook.() -> Unit = {},
): UserPoolIdentityProviderFacebook = UserPoolIdentityProviderFacebook(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildUserPoolIdentityProviderFacebook(id: String, initializer: @AwsCdkDsl UserPoolIdentityProviderFacebook.Builder.() -> Unit = {}): UserPoolIdentityProviderFacebook = UserPoolIdentityProviderFacebook.Builder.create(this, id).apply(initializer).build()
