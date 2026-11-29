package com.faendir.awscdkkt.generated.services.servicediscovery

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.servicediscovery.PublicDnsNamespace
import software.amazon.awscdk.services.servicediscovery.PublicDnsNamespaceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.publicDnsNamespace(
  id: String,
  props: PublicDnsNamespaceProps,
  initializer: @AwsCdkDsl PublicDnsNamespace.() -> Unit = {},
): PublicDnsNamespace = PublicDnsNamespace(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildPublicDnsNamespace(id: String, initializer: @AwsCdkDsl PublicDnsNamespace.Builder.() -> Unit = {}): PublicDnsNamespace = PublicDnsNamespace.Builder.create(this, id).apply(initializer).build()
