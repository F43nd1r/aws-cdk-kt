package com.faendir.awscdkkt.generated.services.iot

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iot.CfnCertificateProvider
import software.amazon.awscdk.services.iot.CfnCertificateProviderProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCertificateProvider(
  id: String,
  props: CfnCertificateProviderProps,
  initializer: @AwsCdkDsl CfnCertificateProvider.() -> Unit = {},
): CfnCertificateProvider = CfnCertificateProvider(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCertificateProvider(id: String, initializer: @AwsCdkDsl CfnCertificateProvider.Builder.() -> Unit = {}): CfnCertificateProvider = CfnCertificateProvider.Builder.create(this, id).apply(initializer).build()
