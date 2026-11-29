package com.faendir.awscdkkt.generated.services.globalaccelerator.endpoints

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.ec2.IInstance
import software.amazon.awscdk.services.globalaccelerator.endpoints.InstanceEndpoint

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildInstanceEndpoint(instance: IInstance, initializer: @AwsCdkDsl InstanceEndpoint.Builder.() -> Unit = {}): InstanceEndpoint = InstanceEndpoint.Builder.create(instance).apply(initializer).build()
