package com.faendir.awscdkkt.generated.cxapi

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.cxapi.CloudAssembly

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildCloudAssembly(directory: String, initializer: @AwsCdkDsl CloudAssembly.Builder.() -> Unit = {}): CloudAssembly = CloudAssembly.Builder.create(directory).apply(initializer).build()
