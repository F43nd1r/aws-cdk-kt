package com.faendir.awscdkkt.generated.pipelines

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.pipelines.ShellStep

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildShellStep(id: String, initializer: @AwsCdkDsl ShellStep.Builder.() -> Unit = {}): ShellStep = ShellStep.Builder.create(id).apply(initializer).build()
