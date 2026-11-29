package com.faendir.awscdkkt.generated.services.supportapp

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.supportapp.CfnSlackWorkspaceConfiguration
import software.amazon.awscdk.services.supportapp.CfnSlackWorkspaceConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSlackWorkspaceConfiguration(
  id: String,
  props: CfnSlackWorkspaceConfigurationProps,
  initializer: @AwsCdkDsl CfnSlackWorkspaceConfiguration.() -> Unit = {},
): CfnSlackWorkspaceConfiguration = CfnSlackWorkspaceConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSlackWorkspaceConfiguration(id: String, initializer: @AwsCdkDsl CfnSlackWorkspaceConfiguration.Builder.() -> Unit = {}): CfnSlackWorkspaceConfiguration = CfnSlackWorkspaceConfiguration.Builder.create(this, id).apply(initializer).build()
