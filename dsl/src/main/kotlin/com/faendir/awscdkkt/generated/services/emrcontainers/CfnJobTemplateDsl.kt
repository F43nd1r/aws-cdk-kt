package com.faendir.awscdkkt.generated.services.emrcontainers

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.emrcontainers.CfnJobTemplate
import software.amazon.awscdk.services.emrcontainers.CfnJobTemplateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnJobTemplate(
  id: String,
  props: CfnJobTemplateProps,
  initializer: @AwsCdkDsl CfnJobTemplate.() -> Unit = {},
): CfnJobTemplate = CfnJobTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnJobTemplate(id: String, initializer: @AwsCdkDsl CfnJobTemplate.Builder.() -> Unit = {}): CfnJobTemplate = CfnJobTemplate.Builder.create(this, id).apply(initializer).build()
