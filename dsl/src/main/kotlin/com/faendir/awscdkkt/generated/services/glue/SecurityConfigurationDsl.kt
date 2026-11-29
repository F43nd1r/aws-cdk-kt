package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.SecurityConfiguration
import software.amazon.awscdk.services.glue.SecurityConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.securityConfiguration(id: String, initializer: @AwsCdkDsl SecurityConfiguration.() -> Unit = {}): SecurityConfiguration = SecurityConfiguration(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.securityConfiguration(
  id: String,
  props: SecurityConfigurationProps,
  initializer: @AwsCdkDsl SecurityConfiguration.() -> Unit = {},
): SecurityConfiguration = SecurityConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildSecurityConfiguration(id: String, initializer: @AwsCdkDsl SecurityConfiguration.Builder.() -> Unit = {}): SecurityConfiguration = SecurityConfiguration.Builder.create(this, id).apply(initializer).build()
