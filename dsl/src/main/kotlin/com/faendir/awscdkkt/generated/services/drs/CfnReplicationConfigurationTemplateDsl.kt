package com.faendir.awscdkkt.generated.services.drs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.drs.CfnReplicationConfigurationTemplate
import software.amazon.awscdk.services.drs.CfnReplicationConfigurationTemplateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnReplicationConfigurationTemplate(
  id: String,
  props: CfnReplicationConfigurationTemplateProps,
  initializer: @AwsCdkDsl CfnReplicationConfigurationTemplate.() -> Unit = {},
): CfnReplicationConfigurationTemplate = CfnReplicationConfigurationTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnReplicationConfigurationTemplate(id: String, initializer: @AwsCdkDsl CfnReplicationConfigurationTemplate.Builder.() -> Unit = {}): CfnReplicationConfigurationTemplate = CfnReplicationConfigurationTemplate.Builder.create(this, id).apply(initializer).build()
