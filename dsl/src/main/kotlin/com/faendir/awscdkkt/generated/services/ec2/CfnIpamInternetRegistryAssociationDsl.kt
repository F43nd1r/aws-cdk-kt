package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnIpamInternetRegistryAssociation
import software.amazon.awscdk.services.ec2.CfnIpamInternetRegistryAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIpamInternetRegistryAssociation(
  id: String,
  props: CfnIpamInternetRegistryAssociationProps,
  initializer: @AwsCdkDsl CfnIpamInternetRegistryAssociation.() -> Unit = {},
): CfnIpamInternetRegistryAssociation = CfnIpamInternetRegistryAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIpamInternetRegistryAssociation(id: String, initializer: @AwsCdkDsl CfnIpamInternetRegistryAssociation.Builder.() -> Unit = {}): CfnIpamInternetRegistryAssociation = CfnIpamInternetRegistryAssociation.Builder.create(this, id).apply(initializer).build()
