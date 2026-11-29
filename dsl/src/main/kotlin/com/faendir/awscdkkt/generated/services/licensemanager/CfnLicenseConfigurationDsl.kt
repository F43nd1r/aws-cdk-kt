package com.faendir.awscdkkt.generated.services.licensemanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.licensemanager.CfnLicenseConfiguration
import software.amazon.awscdk.services.licensemanager.CfnLicenseConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLicenseConfiguration(
  id: String,
  props: CfnLicenseConfigurationProps,
  initializer: @AwsCdkDsl CfnLicenseConfiguration.() -> Unit = {},
): CfnLicenseConfiguration = CfnLicenseConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLicenseConfiguration(id: String, initializer: @AwsCdkDsl CfnLicenseConfiguration.Builder.() -> Unit = {}): CfnLicenseConfiguration = CfnLicenseConfiguration.Builder.create(this, id).apply(initializer).build()
