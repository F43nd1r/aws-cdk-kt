package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.UserPoolClient
import software.amazon.awscdk.services.cognito.UserPoolClientProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.userPoolClient(
  id: String,
  props: UserPoolClientProps,
  initializer: @AwsCdkDsl UserPoolClient.() -> Unit = {},
): UserPoolClient = UserPoolClient(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildUserPoolClient(id: String, initializer: @AwsCdkDsl UserPoolClient.Builder.() -> Unit = {}): UserPoolClient = UserPoolClient.Builder.create(this, id).apply(initializer).build()
