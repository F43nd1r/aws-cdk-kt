package com.faendir.awscdkkt.generated.services.connect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.connect.CfnInstanceStorageConfig
import software.amazon.awscdk.services.connect.CfnInstanceStorageConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInstanceStorageConfig(
  id: String,
  props: CfnInstanceStorageConfigProps,
  initializer: @AwsCdkDsl CfnInstanceStorageConfig.() -> Unit = {},
): CfnInstanceStorageConfig = CfnInstanceStorageConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnInstanceStorageConfig(id: String, initializer: @AwsCdkDsl CfnInstanceStorageConfig.Builder.() -> Unit = {}): CfnInstanceStorageConfig = CfnInstanceStorageConfig.Builder.create(this, id).apply(initializer).build()
