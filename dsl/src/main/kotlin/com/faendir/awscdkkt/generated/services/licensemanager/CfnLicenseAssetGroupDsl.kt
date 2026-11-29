package com.faendir.awscdkkt.generated.services.licensemanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.licensemanager.CfnLicenseAssetGroup
import software.amazon.awscdk.services.licensemanager.CfnLicenseAssetGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLicenseAssetGroup(
  id: String,
  props: CfnLicenseAssetGroupProps,
  initializer: @AwsCdkDsl CfnLicenseAssetGroup.() -> Unit = {},
): CfnLicenseAssetGroup = CfnLicenseAssetGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLicenseAssetGroup(id: String, initializer: @AwsCdkDsl CfnLicenseAssetGroup.Builder.() -> Unit = {}): CfnLicenseAssetGroup = CfnLicenseAssetGroup.Builder.create(this, id).apply(initializer).build()
