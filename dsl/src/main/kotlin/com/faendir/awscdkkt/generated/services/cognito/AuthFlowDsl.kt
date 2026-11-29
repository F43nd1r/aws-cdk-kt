package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.cognito.AuthFlow

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildAuthFlow(initializer: @AwsCdkDsl AuthFlow.Builder.() -> Unit = {}): AuthFlow = AuthFlow.Builder().apply(initializer).build()
