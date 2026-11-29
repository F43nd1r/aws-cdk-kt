package com.faendir.awscdkkt.generated.services.inspectorv2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.inspectorv2.CfnCisScanConfiguration
import software.amazon.awscdk.services.inspectorv2.CfnCisScanConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCisScanConfiguration(
  id: String,
  props: CfnCisScanConfigurationProps,
  initializer: @AwsCdkDsl CfnCisScanConfiguration.() -> Unit = {},
): CfnCisScanConfiguration = CfnCisScanConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCisScanConfiguration(id: String, initializer: @AwsCdkDsl CfnCisScanConfiguration.Builder.() -> Unit = {}): CfnCisScanConfiguration = CfnCisScanConfiguration.Builder.create(this, id).apply(initializer).build()
