package com.faendir.awscdkkt.generated.services.devopsagent

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.devopsagent.CfnAsset
import software.amazon.awscdk.services.devopsagent.CfnAssetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAsset(
  id: String,
  props: CfnAssetProps,
  initializer: @AwsCdkDsl CfnAsset.() -> Unit = {},
): CfnAsset = CfnAsset(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAsset(id: String, initializer: @AwsCdkDsl CfnAsset.Builder.() -> Unit = {}): CfnAsset = CfnAsset.Builder.create(this, id).apply(initializer).build()
