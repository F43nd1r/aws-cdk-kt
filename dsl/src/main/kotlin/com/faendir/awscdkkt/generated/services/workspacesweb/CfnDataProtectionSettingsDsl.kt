package com.faendir.awscdkkt.generated.services.workspacesweb

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.workspacesweb.CfnDataProtectionSettings
import software.amazon.awscdk.services.workspacesweb.CfnDataProtectionSettingsProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDataProtectionSettings(id: String, initializer: @AwsCdkDsl CfnDataProtectionSettings.() -> Unit = {}): CfnDataProtectionSettings = CfnDataProtectionSettings(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDataProtectionSettings(
  id: String,
  props: CfnDataProtectionSettingsProps,
  initializer: @AwsCdkDsl CfnDataProtectionSettings.() -> Unit = {},
): CfnDataProtectionSettings = CfnDataProtectionSettings(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDataProtectionSettings(id: String, initializer: @AwsCdkDsl CfnDataProtectionSettings.Builder.() -> Unit = {}): CfnDataProtectionSettings = CfnDataProtectionSettings.Builder.create(this, id).apply(initializer).build()
