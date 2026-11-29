package com.faendir.awscdkkt.generated.services.smsvoice

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.smsvoice.CfnNotifyConfiguration
import software.amazon.awscdk.services.smsvoice.CfnNotifyConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnNotifyConfiguration(
  id: String,
  props: CfnNotifyConfigurationProps,
  initializer: @AwsCdkDsl CfnNotifyConfiguration.() -> Unit = {},
): CfnNotifyConfiguration = CfnNotifyConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnNotifyConfiguration(id: String, initializer: @AwsCdkDsl CfnNotifyConfiguration.Builder.() -> Unit = {}): CfnNotifyConfiguration = CfnNotifyConfiguration.Builder.create(this, id).apply(initializer).build()
