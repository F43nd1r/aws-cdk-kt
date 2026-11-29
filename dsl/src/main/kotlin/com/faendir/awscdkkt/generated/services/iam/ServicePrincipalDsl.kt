package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.ServicePrincipal

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildServicePrincipal(service: String, initializer: @AwsCdkDsl ServicePrincipal.Builder.() -> Unit = {}): ServicePrincipal = ServicePrincipal.Builder.create(service).apply(initializer).build()
