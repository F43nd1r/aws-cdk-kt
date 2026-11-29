package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.CfnCertificateAuthority
import software.amazon.awscdk.services.eks_v2.CfnCertificateAuthorityProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCertificateAuthority(
  id: String,
  props: CfnCertificateAuthorityProps,
  initializer: @AwsCdkDsl CfnCertificateAuthority.() -> Unit = {},
): CfnCertificateAuthority = CfnCertificateAuthority(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCertificateAuthority(id: String, initializer: @AwsCdkDsl CfnCertificateAuthority.Builder.() -> Unit = {}): CfnCertificateAuthority = CfnCertificateAuthority.Builder.create(this, id).apply(initializer).build()
