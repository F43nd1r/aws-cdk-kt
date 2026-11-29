package com.faendir.awscdkkt.generated.services.vpclattice

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.vpclattice.CfnServiceNetworkServiceAssociation
import software.amazon.awscdk.services.vpclattice.CfnServiceNetworkServiceAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnServiceNetworkServiceAssociation(id: String, initializer: @AwsCdkDsl CfnServiceNetworkServiceAssociation.() -> Unit = {}): CfnServiceNetworkServiceAssociation = CfnServiceNetworkServiceAssociation(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnServiceNetworkServiceAssociation(
  id: String,
  props: CfnServiceNetworkServiceAssociationProps,
  initializer: @AwsCdkDsl CfnServiceNetworkServiceAssociation.() -> Unit = {},
): CfnServiceNetworkServiceAssociation = CfnServiceNetworkServiceAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnServiceNetworkServiceAssociation(id: String, initializer: @AwsCdkDsl CfnServiceNetworkServiceAssociation.Builder.() -> Unit = {}): CfnServiceNetworkServiceAssociation = CfnServiceNetworkServiceAssociation.Builder.create(this, id).apply(initializer).build()
