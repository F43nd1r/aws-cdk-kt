package com.faendir.awscdkkt.generated.services.networkfirewall

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.networkfirewall.CfnContainerAssociation
import software.amazon.awscdk.services.networkfirewall.CfnContainerAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnContainerAssociation(
  id: String,
  props: CfnContainerAssociationProps,
  initializer: @AwsCdkDsl CfnContainerAssociation.() -> Unit = {},
): CfnContainerAssociation = CfnContainerAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnContainerAssociation(id: String, initializer: @AwsCdkDsl CfnContainerAssociation.Builder.() -> Unit = {}): CfnContainerAssociation = CfnContainerAssociation.Builder.create(this, id).apply(initializer).build()
