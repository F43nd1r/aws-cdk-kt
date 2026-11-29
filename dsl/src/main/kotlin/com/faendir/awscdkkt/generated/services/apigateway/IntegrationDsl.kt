package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.Integration

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildIntegration(initializer: @AwsCdkDsl Integration.Builder.() -> Unit = {}): Integration = Integration.Builder.create().apply(initializer).build()
