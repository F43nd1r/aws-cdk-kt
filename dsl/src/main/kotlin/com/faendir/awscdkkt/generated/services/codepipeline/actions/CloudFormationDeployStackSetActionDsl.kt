package com.faendir.awscdkkt.generated.services.codepipeline.actions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.codepipeline.actions.CloudFormationDeployStackSetAction

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildCloudFormationDeployStackSetAction(initializer: @AwsCdkDsl CloudFormationDeployStackSetAction.Builder.() -> Unit = {}): CloudFormationDeployStackSetAction = CloudFormationDeployStackSetAction.Builder.create().apply(initializer).build()
