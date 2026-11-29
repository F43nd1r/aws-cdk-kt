package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.HttpIntegration

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildHttpIntegration(url: String, initializer: @AwsCdkDsl HttpIntegration.Builder.() -> Unit = {}): HttpIntegration = HttpIntegration.Builder.create(url).apply(initializer).build()
