package com.faendir.awscdkkt.generated.services.bedrock

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrock.CfnRetrievalInstruction
import software.amazon.awscdk.services.bedrock.CfnRetrievalInstructionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRetrievalInstruction(
  id: String,
  props: CfnRetrievalInstructionProps,
  initializer: @AwsCdkDsl CfnRetrievalInstruction.() -> Unit = {},
): CfnRetrievalInstruction = CfnRetrievalInstruction(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRetrievalInstruction(id: String, initializer: @AwsCdkDsl CfnRetrievalInstruction.Builder.() -> Unit = {}): CfnRetrievalInstruction = CfnRetrievalInstruction.Builder.create(this, id).apply(initializer).build()
