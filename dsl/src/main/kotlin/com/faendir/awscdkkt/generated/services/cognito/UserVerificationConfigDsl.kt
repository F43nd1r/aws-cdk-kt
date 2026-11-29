package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.cognito.UserVerificationConfig

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildUserVerificationConfig(initializer: @AwsCdkDsl UserVerificationConfig.Builder.() -> Unit = {}): UserVerificationConfig = UserVerificationConfig.Builder().apply(initializer).build()
