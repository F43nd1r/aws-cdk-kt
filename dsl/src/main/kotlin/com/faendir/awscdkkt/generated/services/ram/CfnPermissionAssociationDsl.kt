package com.faendir.awscdkkt.generated.services.ram

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ram.CfnPermissionAssociation
import software.amazon.awscdk.services.ram.CfnPermissionAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPermissionAssociation(
  id: String,
  props: CfnPermissionAssociationProps,
  initializer: @AwsCdkDsl CfnPermissionAssociation.() -> Unit = {},
): CfnPermissionAssociation = CfnPermissionAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPermissionAssociation(id: String, initializer: @AwsCdkDsl CfnPermissionAssociation.Builder.() -> Unit = {}): CfnPermissionAssociation = CfnPermissionAssociation.Builder.create(this, id).apply(initializer).build()
