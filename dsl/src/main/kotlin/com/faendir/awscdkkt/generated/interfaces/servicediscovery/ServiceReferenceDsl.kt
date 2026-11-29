package com.faendir.awscdkkt.generated.interfaces.servicediscovery

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.servicediscovery.ServiceReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildServiceReference(initializer: @AwsCdkDsl ServiceReference.Builder.() -> Unit = {}): ServiceReference = ServiceReference.Builder().apply(initializer).build()
