package com.faendir.awscdkkt.generated.services.connect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.connect.CfnPrompt
import software.amazon.awscdk.services.connect.CfnPromptProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPrompt(
  id: String,
  props: CfnPromptProps,
  initializer: @AwsCdkDsl CfnPrompt.() -> Unit = {},
): CfnPrompt = CfnPrompt(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPrompt(id: String, initializer: @AwsCdkDsl CfnPrompt.Builder.() -> Unit = {}): CfnPrompt = CfnPrompt.Builder.create(this, id).apply(initializer).build()
