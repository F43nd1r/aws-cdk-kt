package com.faendir.awscdkkt.generated.services.mgn

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mgn.CfnLaunchConfigurationTemplate
import software.amazon.awscdk.services.mgn.CfnLaunchConfigurationTemplateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLaunchConfigurationTemplate(id: String, initializer: @AwsCdkDsl CfnLaunchConfigurationTemplate.() -> Unit = {}): CfnLaunchConfigurationTemplate = CfnLaunchConfigurationTemplate(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLaunchConfigurationTemplate(
  id: String,
  props: CfnLaunchConfigurationTemplateProps,
  initializer: @AwsCdkDsl CfnLaunchConfigurationTemplate.() -> Unit = {},
): CfnLaunchConfigurationTemplate = CfnLaunchConfigurationTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLaunchConfigurationTemplate(id: String, initializer: @AwsCdkDsl CfnLaunchConfigurationTemplate.Builder.() -> Unit = {}): CfnLaunchConfigurationTemplate = CfnLaunchConfigurationTemplate.Builder.create(this, id).apply(initializer).build()
