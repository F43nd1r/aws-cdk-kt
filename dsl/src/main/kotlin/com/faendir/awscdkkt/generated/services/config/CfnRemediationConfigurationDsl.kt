package com.faendir.awscdkkt.generated.services.config

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.config.CfnRemediationConfiguration
import software.amazon.awscdk.services.config.CfnRemediationConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRemediationConfiguration(
  id: String,
  props: CfnRemediationConfigurationProps,
  initializer: @AwsCdkDsl CfnRemediationConfiguration.() -> Unit = {},
): CfnRemediationConfiguration = CfnRemediationConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRemediationConfiguration(id: String, initializer: @AwsCdkDsl CfnRemediationConfiguration.Builder.() -> Unit = {}): CfnRemediationConfiguration = CfnRemediationConfiguration.Builder.create(this, id).apply(initializer).build()
