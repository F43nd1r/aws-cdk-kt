package com.faendir.awscdkkt.generated.services.servicecatalog

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.servicecatalog.CfnTagOptionAssociation
import software.amazon.awscdk.services.servicecatalog.CfnTagOptionAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTagOptionAssociation(id: String, initializer: @AwsCdkDsl CfnTagOptionAssociation.() -> Unit = {}): CfnTagOptionAssociation = CfnTagOptionAssociation(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTagOptionAssociation(
  id: String,
  props: CfnTagOptionAssociationProps,
  initializer: @AwsCdkDsl CfnTagOptionAssociation.() -> Unit = {},
): CfnTagOptionAssociation = CfnTagOptionAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTagOptionAssociation(id: String, initializer: @AwsCdkDsl CfnTagOptionAssociation.Builder.() -> Unit = {}): CfnTagOptionAssociation = CfnTagOptionAssociation.Builder.create(this, id).apply(initializer).build()
