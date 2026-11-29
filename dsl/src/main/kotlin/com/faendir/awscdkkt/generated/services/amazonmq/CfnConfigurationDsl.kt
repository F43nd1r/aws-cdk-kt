package com.faendir.awscdkkt.generated.services.amazonmq

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.amazonmq.CfnConfiguration
import software.amazon.awscdk.services.amazonmq.CfnConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnConfiguration(
  id: String,
  props: CfnConfigurationProps,
  initializer: @AwsCdkDsl CfnConfiguration.() -> Unit = {},
): CfnConfiguration = CfnConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnConfiguration(id: String, initializer: @AwsCdkDsl CfnConfiguration.Builder.() -> Unit = {}): CfnConfiguration = CfnConfiguration.Builder.create(this, id).apply(initializer).build()
