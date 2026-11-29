package com.faendir.awscdkkt.generated.services.ivs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ivs.CfnAdConfiguration
import software.amazon.awscdk.services.ivs.CfnAdConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAdConfiguration(
  id: String,
  props: CfnAdConfigurationProps,
  initializer: @AwsCdkDsl CfnAdConfiguration.() -> Unit = {},
): CfnAdConfiguration = CfnAdConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAdConfiguration(id: String, initializer: @AwsCdkDsl CfnAdConfiguration.Builder.() -> Unit = {}): CfnAdConfiguration = CfnAdConfiguration.Builder.create(this, id).apply(initializer).build()
