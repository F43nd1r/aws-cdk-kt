package com.faendir.awscdkkt.generated.services.codepipeline.actions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.codepipeline.actions.CodeBuildAction

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildCodeBuildAction(initializer: @AwsCdkDsl CodeBuildAction.Builder.() -> Unit = {}): CodeBuildAction = CodeBuildAction.Builder.create().apply(initializer).build()
