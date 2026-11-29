package com.faendir.awscdkkt.generated.services.ssm

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ssm.CfnDefaultHostManagementConfiguration
import software.amazon.awscdk.services.ssm.CfnDefaultHostManagementConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDefaultHostManagementConfiguration(
  id: String,
  props: CfnDefaultHostManagementConfigurationProps,
  initializer: @AwsCdkDsl CfnDefaultHostManagementConfiguration.() -> Unit = {},
): CfnDefaultHostManagementConfiguration = CfnDefaultHostManagementConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDefaultHostManagementConfiguration(id: String, initializer: @AwsCdkDsl CfnDefaultHostManagementConfiguration.Builder.() -> Unit = {}): CfnDefaultHostManagementConfiguration = CfnDefaultHostManagementConfiguration.Builder.create(this, id).apply(initializer).build()
