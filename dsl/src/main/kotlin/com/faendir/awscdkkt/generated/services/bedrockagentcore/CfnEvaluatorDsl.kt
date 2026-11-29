package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.CfnEvaluator
import software.amazon.awscdk.services.bedrockagentcore.CfnEvaluatorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEvaluator(
  id: String,
  props: CfnEvaluatorProps,
  initializer: @AwsCdkDsl CfnEvaluator.() -> Unit = {},
): CfnEvaluator = CfnEvaluator(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEvaluator(id: String, initializer: @AwsCdkDsl CfnEvaluator.Builder.() -> Unit = {}): CfnEvaluator = CfnEvaluator.Builder.create(this, id).apply(initializer).build()
