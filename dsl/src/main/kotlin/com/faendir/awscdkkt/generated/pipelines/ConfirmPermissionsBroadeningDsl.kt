package com.faendir.awscdkkt.generated.pipelines

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.pipelines.ConfirmPermissionsBroadening

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildConfirmPermissionsBroadening(id: String, initializer: @AwsCdkDsl ConfirmPermissionsBroadening.Builder.() -> Unit = {}): ConfirmPermissionsBroadening = ConfirmPermissionsBroadening.Builder.create(id).apply(initializer).build()
