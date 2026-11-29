package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.cognito.SignInPolicy

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSignInPolicy(initializer: @AwsCdkDsl SignInPolicy.Builder.() -> Unit = {}): SignInPolicy = SignInPolicy.Builder().apply(initializer).build()
