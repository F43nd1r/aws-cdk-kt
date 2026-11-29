package com.faendir.awscdkkt.generated.services.ram

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ram.CfnPrincipalAssociation
import software.amazon.awscdk.services.ram.CfnPrincipalAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPrincipalAssociation(
  id: String,
  props: CfnPrincipalAssociationProps,
  initializer: @AwsCdkDsl CfnPrincipalAssociation.() -> Unit = {},
): CfnPrincipalAssociation = CfnPrincipalAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPrincipalAssociation(id: String, initializer: @AwsCdkDsl CfnPrincipalAssociation.Builder.() -> Unit = {}): CfnPrincipalAssociation = CfnPrincipalAssociation.Builder.create(this, id).apply(initializer).build()
