package com.faendir.awscdkkt.generated.services.networkmanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.networkmanager.CfnContextStoreAssociation
import software.amazon.awscdk.services.networkmanager.CfnContextStoreAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnContextStoreAssociation(
  id: String,
  props: CfnContextStoreAssociationProps,
  initializer: @AwsCdkDsl CfnContextStoreAssociation.() -> Unit = {},
): CfnContextStoreAssociation = CfnContextStoreAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnContextStoreAssociation(id: String, initializer: @AwsCdkDsl CfnContextStoreAssociation.Builder.() -> Unit = {}): CfnContextStoreAssociation = CfnContextStoreAssociation.Builder.create(this, id).apply(initializer).build()
