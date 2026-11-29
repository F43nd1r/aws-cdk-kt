package com.faendir.awscdkkt.generated.services.wellarchitected

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wellarchitected.CfnReviewTemplate
import software.amazon.awscdk.services.wellarchitected.CfnReviewTemplateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnReviewTemplate(
  id: String,
  props: CfnReviewTemplateProps,
  initializer: @AwsCdkDsl CfnReviewTemplate.() -> Unit = {},
): CfnReviewTemplate = CfnReviewTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnReviewTemplate(id: String, initializer: @AwsCdkDsl CfnReviewTemplate.Builder.() -> Unit = {}): CfnReviewTemplate = CfnReviewTemplate.Builder.create(this, id).apply(initializer).build()
