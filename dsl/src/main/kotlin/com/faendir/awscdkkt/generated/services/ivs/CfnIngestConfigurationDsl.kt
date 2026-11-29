package com.faendir.awscdkkt.generated.services.ivs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ivs.CfnIngestConfiguration
import software.amazon.awscdk.services.ivs.CfnIngestConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIngestConfiguration(id: String, initializer: @AwsCdkDsl CfnIngestConfiguration.() -> Unit = {}): CfnIngestConfiguration = CfnIngestConfiguration(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIngestConfiguration(
  id: String,
  props: CfnIngestConfigurationProps,
  initializer: @AwsCdkDsl CfnIngestConfiguration.() -> Unit = {},
): CfnIngestConfiguration = CfnIngestConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIngestConfiguration(id: String, initializer: @AwsCdkDsl CfnIngestConfiguration.Builder.() -> Unit = {}): CfnIngestConfiguration = CfnIngestConfiguration.Builder.create(this, id).apply(initializer).build()
