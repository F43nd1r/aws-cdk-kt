package com.faendir.awscdkkt.generated.services.servicecatalogappregistry

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.servicecatalogappregistry.CfnAttributeGroup
import software.amazon.awscdk.services.servicecatalogappregistry.CfnAttributeGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAttributeGroup(
  id: String,
  props: CfnAttributeGroupProps,
  initializer: @AwsCdkDsl CfnAttributeGroup.() -> Unit = {},
): CfnAttributeGroup = CfnAttributeGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAttributeGroup(id: String, initializer: @AwsCdkDsl CfnAttributeGroup.Builder.() -> Unit = {}): CfnAttributeGroup = CfnAttributeGroup.Builder.create(this, id).apply(initializer).build()
