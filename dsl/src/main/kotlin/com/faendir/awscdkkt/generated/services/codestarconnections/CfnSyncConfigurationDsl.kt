package com.faendir.awscdkkt.generated.services.codestarconnections

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.codestarconnections.CfnSyncConfiguration
import software.amazon.awscdk.services.codestarconnections.CfnSyncConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSyncConfiguration(
  id: String,
  props: CfnSyncConfigurationProps,
  initializer: @AwsCdkDsl CfnSyncConfiguration.() -> Unit = {},
): CfnSyncConfiguration = CfnSyncConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSyncConfiguration(id: String, initializer: @AwsCdkDsl CfnSyncConfiguration.Builder.() -> Unit = {}): CfnSyncConfiguration = CfnSyncConfiguration.Builder.create(this, id).apply(initializer).build()
