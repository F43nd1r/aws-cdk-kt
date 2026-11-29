package com.faendir.awscdkkt.generated.interfaces.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.cognito.UserPoolUserReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildUserPoolUserReference(initializer: @AwsCdkDsl UserPoolUserReference.Builder.() -> Unit = {}): UserPoolUserReference = UserPoolUserReference.Builder().apply(initializer).build()
