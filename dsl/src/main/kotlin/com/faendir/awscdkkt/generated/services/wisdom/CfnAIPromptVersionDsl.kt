package com.faendir.awscdkkt.generated.services.wisdom

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wisdom.CfnAIPromptVersion
import software.amazon.awscdk.services.wisdom.CfnAIPromptVersionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAIPromptVersion(
  id: String,
  props: CfnAIPromptVersionProps,
  initializer: @AwsCdkDsl CfnAIPromptVersion.() -> Unit = {},
): CfnAIPromptVersion = CfnAIPromptVersion(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAIPromptVersion(id: String, initializer: @AwsCdkDsl CfnAIPromptVersion.Builder.() -> Unit = {}): CfnAIPromptVersion = CfnAIPromptVersion.Builder.create(this, id).apply(initializer).build()
