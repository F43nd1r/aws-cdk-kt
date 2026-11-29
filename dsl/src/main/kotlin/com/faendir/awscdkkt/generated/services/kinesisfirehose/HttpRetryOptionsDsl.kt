package com.faendir.awscdkkt.generated.services.kinesisfirehose

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.kinesisfirehose.HttpRetryOptions

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildHttpRetryOptions(initializer: @AwsCdkDsl HttpRetryOptions.Builder.() -> Unit = {}): HttpRetryOptions = HttpRetryOptions.Builder().apply(initializer).build()
