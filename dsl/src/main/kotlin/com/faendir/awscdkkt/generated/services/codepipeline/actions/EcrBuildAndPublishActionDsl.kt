package com.faendir.awscdkkt.generated.services.codepipeline.actions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.codepipeline.actions.EcrBuildAndPublishAction

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildEcrBuildAndPublishAction(initializer: @AwsCdkDsl EcrBuildAndPublishAction.Builder.() -> Unit = {}): EcrBuildAndPublishAction = EcrBuildAndPublishAction.Builder.create().apply(initializer).build()
