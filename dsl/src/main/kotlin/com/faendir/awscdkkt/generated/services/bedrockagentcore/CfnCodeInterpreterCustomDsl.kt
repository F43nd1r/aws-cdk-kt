package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.CfnCodeInterpreterCustom
import software.amazon.awscdk.services.bedrockagentcore.CfnCodeInterpreterCustomProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCodeInterpreterCustom(
  id: String,
  props: CfnCodeInterpreterCustomProps,
  initializer: @AwsCdkDsl CfnCodeInterpreterCustom.() -> Unit = {},
): CfnCodeInterpreterCustom = CfnCodeInterpreterCustom(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCodeInterpreterCustom(id: String, initializer: @AwsCdkDsl CfnCodeInterpreterCustom.Builder.() -> Unit = {}): CfnCodeInterpreterCustom = CfnCodeInterpreterCustom.Builder.create(this, id).apply(initializer).build()
