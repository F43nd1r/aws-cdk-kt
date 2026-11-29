package com.faendir.awscdkkt.generated.services.chime

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.chime.CfnMediaInsightsPipelineConfiguration
import software.amazon.awscdk.services.chime.CfnMediaInsightsPipelineConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnMediaInsightsPipelineConfiguration(
  id: String,
  props: CfnMediaInsightsPipelineConfigurationProps,
  initializer: @AwsCdkDsl CfnMediaInsightsPipelineConfiguration.() -> Unit = {},
): CfnMediaInsightsPipelineConfiguration = CfnMediaInsightsPipelineConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnMediaInsightsPipelineConfiguration(id: String, initializer: @AwsCdkDsl CfnMediaInsightsPipelineConfiguration.Builder.() -> Unit = {}): CfnMediaInsightsPipelineConfiguration = CfnMediaInsightsPipelineConfiguration.Builder.create(this, id).apply(initializer).build()
