package com.faendir.awscdkkt.generated.services.appconfig

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.appconfig.Action

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildAction(initializer: @AwsCdkDsl Action.Builder.() -> Unit = {}): Action = Action.Builder.create().apply(initializer).build()
