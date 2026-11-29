package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnEnclaveCertificateIamRoleAssociation
import software.amazon.awscdk.services.ec2.CfnEnclaveCertificateIamRoleAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEnclaveCertificateIamRoleAssociation(
  id: String,
  props: CfnEnclaveCertificateIamRoleAssociationProps,
  initializer: @AwsCdkDsl CfnEnclaveCertificateIamRoleAssociation.() -> Unit = {},
): CfnEnclaveCertificateIamRoleAssociation = CfnEnclaveCertificateIamRoleAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEnclaveCertificateIamRoleAssociation(id: String, initializer: @AwsCdkDsl CfnEnclaveCertificateIamRoleAssociation.Builder.() -> Unit = {}): CfnEnclaveCertificateIamRoleAssociation = CfnEnclaveCertificateIamRoleAssociation.Builder.create(this, id).apply(initializer).build()
