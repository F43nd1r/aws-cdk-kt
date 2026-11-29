package com.faendir.awscdkkt.generated.pipelines

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.pipelines.Wave

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildWave(id: String, initializer: @AwsCdkDsl Wave.Builder.() -> Unit = {}): Wave = Wave.Builder.create(id).apply(initializer).build()
