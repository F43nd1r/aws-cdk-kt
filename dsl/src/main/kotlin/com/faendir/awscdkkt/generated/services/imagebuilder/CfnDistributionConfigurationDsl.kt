package com.faendir.awscdkkt.generated.services.imagebuilder

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.imagebuilder.CfnDistributionConfiguration
import software.amazon.awscdk.services.imagebuilder.CfnDistributionConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDistributionConfiguration(
  id: String,
  props: CfnDistributionConfigurationProps,
  initializer: @AwsCdkDsl CfnDistributionConfiguration.() -> Unit = {},
): CfnDistributionConfiguration = CfnDistributionConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDistributionConfiguration(id: String, initializer: @AwsCdkDsl CfnDistributionConfiguration.Builder.() -> Unit = {}): CfnDistributionConfiguration = CfnDistributionConfiguration.Builder.create(this, id).apply(initializer).build()
