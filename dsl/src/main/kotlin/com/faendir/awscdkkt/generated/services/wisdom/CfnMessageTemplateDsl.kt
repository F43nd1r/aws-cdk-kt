package com.faendir.awscdkkt.generated.services.wisdom

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wisdom.CfnMessageTemplate
import software.amazon.awscdk.services.wisdom.CfnMessageTemplateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnMessageTemplate(
  id: String,
  props: CfnMessageTemplateProps,
  initializer: @AwsCdkDsl CfnMessageTemplate.() -> Unit = {},
): CfnMessageTemplate = CfnMessageTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnMessageTemplate(id: String, initializer: @AwsCdkDsl CfnMessageTemplate.Builder.() -> Unit = {}): CfnMessageTemplate = CfnMessageTemplate.Builder.create(this, id).apply(initializer).build()
