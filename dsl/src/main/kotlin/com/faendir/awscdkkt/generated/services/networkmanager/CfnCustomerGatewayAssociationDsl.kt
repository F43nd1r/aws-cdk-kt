package com.faendir.awscdkkt.generated.services.networkmanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.networkmanager.CfnCustomerGatewayAssociation
import software.amazon.awscdk.services.networkmanager.CfnCustomerGatewayAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCustomerGatewayAssociation(
  id: String,
  props: CfnCustomerGatewayAssociationProps,
  initializer: @AwsCdkDsl CfnCustomerGatewayAssociation.() -> Unit = {},
): CfnCustomerGatewayAssociation = CfnCustomerGatewayAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCustomerGatewayAssociation(id: String, initializer: @AwsCdkDsl CfnCustomerGatewayAssociation.Builder.() -> Unit = {}): CfnCustomerGatewayAssociation = CfnCustomerGatewayAssociation.Builder.create(this, id).apply(initializer).build()
