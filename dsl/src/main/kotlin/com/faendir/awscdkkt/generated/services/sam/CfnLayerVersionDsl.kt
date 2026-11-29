package com.faendir.awscdkkt.generated.services.sam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sam.CfnLayerVersion
import software.amazon.awscdk.services.sam.CfnLayerVersionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLayerVersion(id: String, initializer: @AwsCdkDsl CfnLayerVersion.() -> Unit = {}): CfnLayerVersion = CfnLayerVersion(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLayerVersion(
  id: String,
  props: CfnLayerVersionProps,
  initializer: @AwsCdkDsl CfnLayerVersion.() -> Unit = {},
): CfnLayerVersion = CfnLayerVersion(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLayerVersion(id: String, initializer: @AwsCdkDsl CfnLayerVersion.Builder.() -> Unit = {}): CfnLayerVersion = CfnLayerVersion.Builder.create(this, id).apply(initializer).build()
