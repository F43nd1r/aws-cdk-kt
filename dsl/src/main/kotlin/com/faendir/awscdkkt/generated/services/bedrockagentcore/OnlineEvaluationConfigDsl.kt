package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.OnlineEvaluationConfig
import software.amazon.awscdk.services.bedrockagentcore.OnlineEvaluationConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.onlineEvaluationConfig(
  id: String,
  props: OnlineEvaluationConfigProps,
  initializer: @AwsCdkDsl OnlineEvaluationConfig.() -> Unit = {},
): OnlineEvaluationConfig = OnlineEvaluationConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildOnlineEvaluationConfig(id: String, initializer: @AwsCdkDsl OnlineEvaluationConfig.Builder.() -> Unit = {}): OnlineEvaluationConfig = OnlineEvaluationConfig.Builder.create(this, id).apply(initializer).build()
