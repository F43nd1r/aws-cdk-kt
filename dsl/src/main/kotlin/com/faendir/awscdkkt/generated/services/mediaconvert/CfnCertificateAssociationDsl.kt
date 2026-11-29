package com.faendir.awscdkkt.generated.services.mediaconvert

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediaconvert.CfnCertificateAssociation
import software.amazon.awscdk.services.mediaconvert.CfnCertificateAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCertificateAssociation(
  id: String,
  props: CfnCertificateAssociationProps,
  initializer: @AwsCdkDsl CfnCertificateAssociation.() -> Unit = {},
): CfnCertificateAssociation = CfnCertificateAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCertificateAssociation(id: String, initializer: @AwsCdkDsl CfnCertificateAssociation.Builder.() -> Unit = {}): CfnCertificateAssociation = CfnCertificateAssociation.Builder.create(this, id).apply(initializer).build()
