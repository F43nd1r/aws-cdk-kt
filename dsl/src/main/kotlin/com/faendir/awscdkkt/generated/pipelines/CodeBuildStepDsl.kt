package com.faendir.awscdkkt.generated.pipelines

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.pipelines.CodeBuildStep

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildCodeBuildStep(id: String, initializer: @AwsCdkDsl CodeBuildStep.Builder.() -> Unit = {}): CodeBuildStep = CodeBuildStep.Builder.create(id).apply(initializer).build()
