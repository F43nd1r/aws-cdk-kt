package com.faendir.awscdkkt.generated.services.appconfig

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appconfig.CfnConfigurationProfile
import software.amazon.awscdk.services.appconfig.CfnConfigurationProfileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnConfigurationProfile(
  id: String,
  props: CfnConfigurationProfileProps,
  initializer: @AwsCdkDsl CfnConfigurationProfile.() -> Unit = {},
): CfnConfigurationProfile = CfnConfigurationProfile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnConfigurationProfile(id: String, initializer: @AwsCdkDsl CfnConfigurationProfile.Builder.() -> Unit = {}): CfnConfigurationProfile = CfnConfigurationProfile.Builder.create(this, id).apply(initializer).build()
