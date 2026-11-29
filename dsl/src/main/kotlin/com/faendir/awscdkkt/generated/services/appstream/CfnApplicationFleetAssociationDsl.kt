package com.faendir.awscdkkt.generated.services.appstream

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appstream.CfnApplicationFleetAssociation
import software.amazon.awscdk.services.appstream.CfnApplicationFleetAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnApplicationFleetAssociation(
  id: String,
  props: CfnApplicationFleetAssociationProps,
  initializer: @AwsCdkDsl CfnApplicationFleetAssociation.() -> Unit = {},
): CfnApplicationFleetAssociation = CfnApplicationFleetAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnApplicationFleetAssociation(id: String, initializer: @AwsCdkDsl CfnApplicationFleetAssociation.Builder.() -> Unit = {}): CfnApplicationFleetAssociation = CfnApplicationFleetAssociation.Builder.create(this, id).apply(initializer).build()
