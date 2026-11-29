package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.CfnManagedLoginBranding
import software.amazon.awscdk.services.cognito.CfnManagedLoginBrandingProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnManagedLoginBranding(
  id: String,
  props: CfnManagedLoginBrandingProps,
  initializer: @AwsCdkDsl CfnManagedLoginBranding.() -> Unit = {},
): CfnManagedLoginBranding = CfnManagedLoginBranding(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnManagedLoginBranding(id: String, initializer: @AwsCdkDsl CfnManagedLoginBranding.Builder.() -> Unit = {}): CfnManagedLoginBranding = CfnManagedLoginBranding.Builder.create(this, id).apply(initializer).build()
