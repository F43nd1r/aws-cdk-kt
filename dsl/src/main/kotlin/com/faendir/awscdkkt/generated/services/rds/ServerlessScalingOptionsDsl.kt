package com.faendir.awscdkkt.generated.services.rds

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.rds.ServerlessScalingOptions

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildServerlessScalingOptions(initializer: @AwsCdkDsl ServerlessScalingOptions.Builder.() -> Unit = {}): ServerlessScalingOptions = ServerlessScalingOptions.Builder().apply(initializer).build()
