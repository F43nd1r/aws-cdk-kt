package com.faendir.awscdkkt.generated.services.iotthingsgraph

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iotthingsgraph.CfnFlowTemplate
import software.amazon.awscdk.services.iotthingsgraph.CfnFlowTemplateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFlowTemplate(
  id: String,
  props: CfnFlowTemplateProps,
  initializer: @AwsCdkDsl CfnFlowTemplate.() -> Unit = {},
): CfnFlowTemplate = CfnFlowTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFlowTemplate(id: String, initializer: @AwsCdkDsl CfnFlowTemplate.Builder.() -> Unit = {}): CfnFlowTemplate = CfnFlowTemplate.Builder.create(this, id).apply(initializer).build()
