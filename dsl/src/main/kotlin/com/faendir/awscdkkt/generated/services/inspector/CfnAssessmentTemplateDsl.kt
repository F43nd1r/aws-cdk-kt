package com.faendir.awscdkkt.generated.services.inspector

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.inspector.CfnAssessmentTemplate
import software.amazon.awscdk.services.inspector.CfnAssessmentTemplateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAssessmentTemplate(
  id: String,
  props: CfnAssessmentTemplateProps,
  initializer: @AwsCdkDsl CfnAssessmentTemplate.() -> Unit = {},
): CfnAssessmentTemplate = CfnAssessmentTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAssessmentTemplate(id: String, initializer: @AwsCdkDsl CfnAssessmentTemplate.Builder.() -> Unit = {}): CfnAssessmentTemplate = CfnAssessmentTemplate.Builder.create(this, id).apply(initializer).build()
