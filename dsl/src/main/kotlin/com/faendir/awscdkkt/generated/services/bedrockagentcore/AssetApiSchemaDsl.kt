package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.AssetApiSchema

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildAssetApiSchema(path: String, initializer: @AwsCdkDsl AssetApiSchema.Builder.() -> Unit = {}): AssetApiSchema = AssetApiSchema.Builder.create(path).apply(initializer).build()
