package com.faendir.awscdkkt.generated.services.codepipeline.actions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.codepipeline.actions.LambdaInvokeAction

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildLambdaInvokeAction(initializer: @AwsCdkDsl LambdaInvokeAction.Builder.() -> Unit = {}): LambdaInvokeAction = LambdaInvokeAction.Builder.create().apply(initializer).build()
