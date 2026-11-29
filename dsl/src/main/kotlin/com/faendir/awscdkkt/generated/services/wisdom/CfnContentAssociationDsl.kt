package com.faendir.awscdkkt.generated.services.wisdom

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wisdom.CfnContentAssociation
import software.amazon.awscdk.services.wisdom.CfnContentAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnContentAssociation(
  id: String,
  props: CfnContentAssociationProps,
  initializer: @AwsCdkDsl CfnContentAssociation.() -> Unit = {},
): CfnContentAssociation = CfnContentAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnContentAssociation(id: String, initializer: @AwsCdkDsl CfnContentAssociation.Builder.() -> Unit = {}): CfnContentAssociation = CfnContentAssociation.Builder.create(this, id).apply(initializer).build()
