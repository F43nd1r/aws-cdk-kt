package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.HealthCheck
import software.amazon.awscdk.services.route53.HealthCheckProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.healthCheck(
  id: String,
  props: HealthCheckProps,
  initializer: @AwsCdkDsl HealthCheck.() -> Unit = {},
): HealthCheck = HealthCheck(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildHealthCheck(id: String, initializer: @AwsCdkDsl HealthCheck.Builder.() -> Unit = {}): HealthCheck = HealthCheck.Builder.create(this, id).apply(initializer).build()
