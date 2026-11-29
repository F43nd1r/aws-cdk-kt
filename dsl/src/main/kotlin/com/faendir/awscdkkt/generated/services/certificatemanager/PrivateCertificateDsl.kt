package com.faendir.awscdkkt.generated.services.certificatemanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.certificatemanager.PrivateCertificate
import software.amazon.awscdk.services.certificatemanager.PrivateCertificateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.privateCertificate(
  id: String,
  props: PrivateCertificateProps,
  initializer: @AwsCdkDsl PrivateCertificate.() -> Unit = {},
): PrivateCertificate = PrivateCertificate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildPrivateCertificate(id: String, initializer: @AwsCdkDsl PrivateCertificate.Builder.() -> Unit = {}): PrivateCertificate = PrivateCertificate.Builder.create(this, id).apply(initializer).build()
