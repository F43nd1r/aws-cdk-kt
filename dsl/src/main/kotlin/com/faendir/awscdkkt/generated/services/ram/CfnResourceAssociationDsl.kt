package com.faendir.awscdkkt.generated.services.ram

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ram.CfnResourceAssociation
import software.amazon.awscdk.services.ram.CfnResourceAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResourceAssociation(
  id: String,
  props: CfnResourceAssociationProps,
  initializer: @AwsCdkDsl CfnResourceAssociation.() -> Unit = {},
): CfnResourceAssociation = CfnResourceAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnResourceAssociation(id: String, initializer: @AwsCdkDsl CfnResourceAssociation.Builder.() -> Unit = {}): CfnResourceAssociation = CfnResourceAssociation.Builder.create(this, id).apply(initializer).build()
