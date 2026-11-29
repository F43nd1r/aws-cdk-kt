package com.faendir.awscdkkt.generated.services.codepipeline

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.codepipeline.Trigger

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTrigger(initializer: @AwsCdkDsl Trigger.Builder.() -> Unit = {}): Trigger = Trigger.Builder.create().apply(initializer).build()
