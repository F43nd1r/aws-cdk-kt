package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnFcaPolicyAssociation
import software.amazon.awscdk.services.ec2.CfnFcaPolicyAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFcaPolicyAssociation(
  id: String,
  props: CfnFcaPolicyAssociationProps,
  initializer: @AwsCdkDsl CfnFcaPolicyAssociation.() -> Unit = {},
): CfnFcaPolicyAssociation = CfnFcaPolicyAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFcaPolicyAssociation(id: String, initializer: @AwsCdkDsl CfnFcaPolicyAssociation.Builder.() -> Unit = {}): CfnFcaPolicyAssociation = CfnFcaPolicyAssociation.Builder.create(this, id).apply(initializer).build()
