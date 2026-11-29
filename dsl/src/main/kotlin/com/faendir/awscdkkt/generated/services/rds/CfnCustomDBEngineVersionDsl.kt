package com.faendir.awscdkkt.generated.services.rds

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.rds.CfnCustomDBEngineVersion
import software.amazon.awscdk.services.rds.CfnCustomDBEngineVersionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCustomDBEngineVersion(
  id: String,
  props: CfnCustomDBEngineVersionProps,
  initializer: @AwsCdkDsl CfnCustomDBEngineVersion.() -> Unit = {},
): CfnCustomDBEngineVersion = CfnCustomDBEngineVersion(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCustomDBEngineVersion(id: String, initializer: @AwsCdkDsl CfnCustomDBEngineVersion.Builder.() -> Unit = {}): CfnCustomDBEngineVersion = CfnCustomDBEngineVersion.Builder.create(this, id).apply(initializer).build()
