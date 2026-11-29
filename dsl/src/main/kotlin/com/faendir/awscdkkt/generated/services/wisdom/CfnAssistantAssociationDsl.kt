package com.faendir.awscdkkt.generated.services.wisdom

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wisdom.CfnAssistantAssociation
import software.amazon.awscdk.services.wisdom.CfnAssistantAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAssistantAssociation(
  id: String,
  props: CfnAssistantAssociationProps,
  initializer: @AwsCdkDsl CfnAssistantAssociation.() -> Unit = {},
): CfnAssistantAssociation = CfnAssistantAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAssistantAssociation(id: String, initializer: @AwsCdkDsl CfnAssistantAssociation.Builder.() -> Unit = {}): CfnAssistantAssociation = CfnAssistantAssociation.Builder.create(this, id).apply(initializer).build()
