package com.faendir.awscdkkt.generated.services.appstream

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appstream.CfnStackFleetAssociation
import software.amazon.awscdk.services.appstream.CfnStackFleetAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnStackFleetAssociation(
  id: String,
  props: CfnStackFleetAssociationProps,
  initializer: @AwsCdkDsl CfnStackFleetAssociation.() -> Unit = {},
): CfnStackFleetAssociation = CfnStackFleetAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnStackFleetAssociation(id: String, initializer: @AwsCdkDsl CfnStackFleetAssociation.Builder.() -> Unit = {}): CfnStackFleetAssociation = CfnStackFleetAssociation.Builder.create(this, id).apply(initializer).build()
