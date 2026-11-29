package com.faendir.awscdkkt.generated.services.devopsagent

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.devopsagent.CfnAssociation
import software.amazon.awscdk.services.devopsagent.CfnAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAssociation(
  id: String,
  props: CfnAssociationProps,
  initializer: @AwsCdkDsl CfnAssociation.() -> Unit = {},
): CfnAssociation = CfnAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAssociation(id: String, initializer: @AwsCdkDsl CfnAssociation.Builder.() -> Unit = {}): CfnAssociation = CfnAssociation.Builder.create(this, id).apply(initializer).build()
