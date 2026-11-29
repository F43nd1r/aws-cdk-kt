package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.AssetCode

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildAssetCode(path: String, initializer: @AwsCdkDsl AssetCode.Builder.() -> Unit = {}): AssetCode = AssetCode.Builder.create(path).apply(initializer).build()
