package com.faendir.awscdkkt.generated.interfaces.ecs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.ecs.DaemonReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildDaemonReference(initializer: @AwsCdkDsl DaemonReference.Builder.() -> Unit = {}): DaemonReference = DaemonReference.Builder().apply(initializer).build()
