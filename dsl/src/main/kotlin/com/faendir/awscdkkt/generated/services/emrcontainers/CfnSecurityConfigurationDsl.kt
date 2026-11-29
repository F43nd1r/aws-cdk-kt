package com.faendir.awscdkkt.generated.services.emrcontainers

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.emrcontainers.CfnSecurityConfiguration
import software.amazon.awscdk.services.emrcontainers.CfnSecurityConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSecurityConfiguration(
  id: String,
  props: CfnSecurityConfigurationProps,
  initializer: @AwsCdkDsl CfnSecurityConfiguration.() -> Unit = {},
): CfnSecurityConfiguration = CfnSecurityConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSecurityConfiguration(id: String, initializer: @AwsCdkDsl CfnSecurityConfiguration.Builder.() -> Unit = {}): CfnSecurityConfiguration = CfnSecurityConfiguration.Builder.create(this, id).apply(initializer).build()
