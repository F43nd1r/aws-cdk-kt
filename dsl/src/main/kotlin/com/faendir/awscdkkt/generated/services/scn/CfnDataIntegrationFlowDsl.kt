package com.faendir.awscdkkt.generated.services.scn

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.scn.CfnDataIntegrationFlow
import software.amazon.awscdk.services.scn.CfnDataIntegrationFlowProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDataIntegrationFlow(
  id: String,
  props: CfnDataIntegrationFlowProps,
  initializer: @AwsCdkDsl CfnDataIntegrationFlow.() -> Unit = {},
): CfnDataIntegrationFlow = CfnDataIntegrationFlow(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDataIntegrationFlow(id: String, initializer: @AwsCdkDsl CfnDataIntegrationFlow.Builder.() -> Unit = {}): CfnDataIntegrationFlow = CfnDataIntegrationFlow.Builder.create(this, id).apply(initializer).build()
