package com.faendir.awscdkkt.generated

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.AssetStaging
import software.amazon.awscdk.AssetStagingProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.assetStaging(
  id: String,
  props: AssetStagingProps,
  initializer: @AwsCdkDsl AssetStaging.() -> Unit = {},
): AssetStaging = AssetStaging(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildAssetStaging(id: String, initializer: @AwsCdkDsl AssetStaging.Builder.() -> Unit = {}): AssetStaging = AssetStaging.Builder.create(this, id).apply(initializer).build()
