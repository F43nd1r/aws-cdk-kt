package com.faendir.awscdkkt.generated.interfaces.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.cognito.UserPoolClientReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildUserPoolClientReference(initializer: @AwsCdkDsl UserPoolClientReference.Builder.() -> Unit = {}): UserPoolClientReference = UserPoolClientReference.Builder().apply(initializer).build()
