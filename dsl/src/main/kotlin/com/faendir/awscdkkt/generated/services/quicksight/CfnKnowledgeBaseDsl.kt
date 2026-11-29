package com.faendir.awscdkkt.generated.services.quicksight

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.quicksight.CfnKnowledgeBase
import software.amazon.awscdk.services.quicksight.CfnKnowledgeBaseProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnKnowledgeBase(
  id: String,
  props: CfnKnowledgeBaseProps,
  initializer: @AwsCdkDsl CfnKnowledgeBase.() -> Unit = {},
): CfnKnowledgeBase = CfnKnowledgeBase(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnKnowledgeBase(id: String, initializer: @AwsCdkDsl CfnKnowledgeBase.Builder.() -> Unit = {}): CfnKnowledgeBase = CfnKnowledgeBase.Builder.create(this, id).apply(initializer).build()
