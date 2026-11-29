package com.faendir.awscdkkt.generated.services.codepipeline

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.codepipeline.Rule

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildRule(initializer: @AwsCdkDsl Rule.Builder.() -> Unit = {}): Rule = Rule.Builder.create().apply(initializer).build()
