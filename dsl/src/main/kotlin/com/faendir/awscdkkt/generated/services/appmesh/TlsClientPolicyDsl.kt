package com.faendir.awscdkkt.generated.services.appmesh

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.appmesh.TlsClientPolicy

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTlsClientPolicy(initializer: @AwsCdkDsl TlsClientPolicy.Builder.() -> Unit = {}): TlsClientPolicy = TlsClientPolicy.Builder().apply(initializer).build()
