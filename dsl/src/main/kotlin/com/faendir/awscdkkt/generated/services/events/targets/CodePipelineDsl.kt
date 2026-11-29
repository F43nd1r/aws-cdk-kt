package com.faendir.awscdkkt.generated.services.events.targets

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.codepipeline.IPipelineRef
import software.amazon.awscdk.services.events.targets.CodePipeline

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildCodePipeline(pipeline: IPipelineRef, initializer: @AwsCdkDsl CodePipeline.Builder.() -> Unit = {}): CodePipeline = CodePipeline.Builder.create(pipeline).apply(initializer).build()
