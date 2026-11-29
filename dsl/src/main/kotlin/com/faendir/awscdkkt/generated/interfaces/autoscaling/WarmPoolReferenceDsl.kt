package com.faendir.awscdkkt.generated.interfaces.autoscaling

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.autoscaling.WarmPoolReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildWarmPoolReference(initializer: @AwsCdkDsl WarmPoolReference.Builder.() -> Unit = {}): WarmPoolReference = WarmPoolReference.Builder().apply(initializer).build()
