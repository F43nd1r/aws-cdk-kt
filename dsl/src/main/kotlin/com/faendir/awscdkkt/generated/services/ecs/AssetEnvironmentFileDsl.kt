package com.faendir.awscdkkt.generated.services.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ecs.AssetEnvironmentFile

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildAssetEnvironmentFile(path: String, initializer: @AwsCdkDsl AssetEnvironmentFile.Builder.() -> Unit = {}): AssetEnvironmentFile = AssetEnvironmentFile.Builder.create(path).apply(initializer).build()
