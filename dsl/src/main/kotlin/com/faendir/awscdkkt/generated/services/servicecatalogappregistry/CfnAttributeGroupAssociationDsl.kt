package com.faendir.awscdkkt.generated.services.servicecatalogappregistry

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.servicecatalogappregistry.CfnAttributeGroupAssociation
import software.amazon.awscdk.services.servicecatalogappregistry.CfnAttributeGroupAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAttributeGroupAssociation(
  id: String,
  props: CfnAttributeGroupAssociationProps,
  initializer: @AwsCdkDsl CfnAttributeGroupAssociation.() -> Unit = {},
): CfnAttributeGroupAssociation = CfnAttributeGroupAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAttributeGroupAssociation(id: String, initializer: @AwsCdkDsl CfnAttributeGroupAssociation.Builder.() -> Unit = {}): CfnAttributeGroupAssociation = CfnAttributeGroupAssociation.Builder.create(this, id).apply(initializer).build()
