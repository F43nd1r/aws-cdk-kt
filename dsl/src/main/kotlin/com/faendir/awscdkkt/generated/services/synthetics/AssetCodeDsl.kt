package com.faendir.awscdkkt.generated.services.synthetics

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.synthetics.AssetCode

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildAssetCode(assetPath: String, initializer: @AwsCdkDsl AssetCode.Builder.() -> Unit = {}): AssetCode = AssetCode.Builder.create(assetPath).apply(initializer).build()
