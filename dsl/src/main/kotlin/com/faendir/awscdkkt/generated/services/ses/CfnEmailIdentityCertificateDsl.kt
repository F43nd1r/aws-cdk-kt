package com.faendir.awscdkkt.generated.services.ses

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ses.CfnEmailIdentityCertificate
import software.amazon.awscdk.services.ses.CfnEmailIdentityCertificateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEmailIdentityCertificate(
  id: String,
  props: CfnEmailIdentityCertificateProps,
  initializer: @AwsCdkDsl CfnEmailIdentityCertificate.() -> Unit = {},
): CfnEmailIdentityCertificate = CfnEmailIdentityCertificate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEmailIdentityCertificate(id: String, initializer: @AwsCdkDsl CfnEmailIdentityCertificate.Builder.() -> Unit = {}): CfnEmailIdentityCertificate = CfnEmailIdentityCertificate.Builder.create(this, id).apply(initializer).build()
