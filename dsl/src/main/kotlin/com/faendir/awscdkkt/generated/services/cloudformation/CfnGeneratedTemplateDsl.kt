package com.faendir.awscdkkt.generated.services.cloudformation

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudformation.CfnGeneratedTemplate
import software.amazon.awscdk.services.cloudformation.CfnGeneratedTemplateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnGeneratedTemplate(
  id: String,
  props: CfnGeneratedTemplateProps,
  initializer: @AwsCdkDsl CfnGeneratedTemplate.() -> Unit = {},
): CfnGeneratedTemplate = CfnGeneratedTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnGeneratedTemplate(id: String, initializer: @AwsCdkDsl CfnGeneratedTemplate.Builder.() -> Unit = {}): CfnGeneratedTemplate = CfnGeneratedTemplate.Builder.create(this, id).apply(initializer).build()
