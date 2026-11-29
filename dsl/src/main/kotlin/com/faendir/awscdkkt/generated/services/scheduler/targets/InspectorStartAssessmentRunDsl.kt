package com.faendir.awscdkkt.generated.services.scheduler.targets

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.inspector.IAssessmentTemplateRef
import software.amazon.awscdk.services.scheduler.targets.InspectorStartAssessmentRun

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildInspectorStartAssessmentRun(template: IAssessmentTemplateRef, initializer: @AwsCdkDsl InspectorStartAssessmentRun.Builder.() -> Unit = {}): InspectorStartAssessmentRun = InspectorStartAssessmentRun.Builder.create(template).apply(initializer).build()
