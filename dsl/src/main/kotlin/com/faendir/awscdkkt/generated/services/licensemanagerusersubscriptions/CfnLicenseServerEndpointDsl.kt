package com.faendir.awscdkkt.generated.services.licensemanagerusersubscriptions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.licensemanagerusersubscriptions.CfnLicenseServerEndpoint
import software.amazon.awscdk.services.licensemanagerusersubscriptions.CfnLicenseServerEndpointProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLicenseServerEndpoint(
  id: String,
  props: CfnLicenseServerEndpointProps,
  initializer: @AwsCdkDsl CfnLicenseServerEndpoint.() -> Unit = {},
): CfnLicenseServerEndpoint = CfnLicenseServerEndpoint(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLicenseServerEndpoint(id: String, initializer: @AwsCdkDsl CfnLicenseServerEndpoint.Builder.() -> Unit = {}): CfnLicenseServerEndpoint = CfnLicenseServerEndpoint.Builder.create(this, id).apply(initializer).build()
