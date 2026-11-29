package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.UserPoolResourceServer
import software.amazon.awscdk.services.cognito.UserPoolResourceServerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.userPoolResourceServer(
  id: String,
  props: UserPoolResourceServerProps,
  initializer: @AwsCdkDsl UserPoolResourceServer.() -> Unit = {},
): UserPoolResourceServer = UserPoolResourceServer(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildUserPoolResourceServer(id: String, initializer: @AwsCdkDsl UserPoolResourceServer.Builder.() -> Unit = {}): UserPoolResourceServer = UserPoolResourceServer.Builder.create(this, id).apply(initializer).build()
