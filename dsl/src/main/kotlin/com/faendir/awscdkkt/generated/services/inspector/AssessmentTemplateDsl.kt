package com.faendir.awscdkkt.generated.services.inspector

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.ResourceProps
import software.amazon.awscdk.services.inspector.AssessmentTemplate
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.assessmentTemplate(id: String, initializer: @AwsCdkDsl AssessmentTemplate.() -> Unit = {}): AssessmentTemplate = AssessmentTemplate(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.assessmentTemplate(
  id: String,
  props: ResourceProps,
  initializer: @AwsCdkDsl AssessmentTemplate.() -> Unit = {},
): AssessmentTemplate = AssessmentTemplate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildAssessmentTemplate(id: String, initializer: @AwsCdkDsl AssessmentTemplate.Builder.() -> Unit = {}): AssessmentTemplate = AssessmentTemplate.Builder.create(this, id).apply(initializer).build()
