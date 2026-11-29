package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.UserPoolGroup
import software.amazon.awscdk.services.cognito.UserPoolGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.userPoolGroup(
  id: String,
  props: UserPoolGroupProps,
  initializer: @AwsCdkDsl UserPoolGroup.() -> Unit = {},
): UserPoolGroup = UserPoolGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildUserPoolGroup(id: String, initializer: @AwsCdkDsl UserPoolGroup.Builder.() -> Unit = {}): UserPoolGroup = UserPoolGroup.Builder.create(this, id).apply(initializer).build()
