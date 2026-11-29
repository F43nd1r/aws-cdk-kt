package com.faendir.awscdkkt.generated.services.pinpoint

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pinpoint.CfnApplicationSettings
import software.amazon.awscdk.services.pinpoint.CfnApplicationSettingsProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnApplicationSettings(
  id: String,
  props: CfnApplicationSettingsProps,
  initializer: @AwsCdkDsl CfnApplicationSettings.() -> Unit = {},
): CfnApplicationSettings = CfnApplicationSettings(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnApplicationSettings(id: String, initializer: @AwsCdkDsl CfnApplicationSettings.Builder.() -> Unit = {}): CfnApplicationSettings = CfnApplicationSettings.Builder.create(this, id).apply(initializer).build()
