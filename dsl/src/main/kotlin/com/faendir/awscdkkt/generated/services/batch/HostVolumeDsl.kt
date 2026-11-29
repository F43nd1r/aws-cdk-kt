package com.faendir.awscdkkt.generated.services.batch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.batch.HostVolume

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildHostVolume(initializer: @AwsCdkDsl HostVolume.Builder.() -> Unit = {}): HostVolume = HostVolume.Builder.create().apply(initializer).build()
