package com.faendir.awscdkkt.generated.services.kinesisfirehose

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.kinesisfirehose.CloudWatchLogProcessor

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildCloudWatchLogProcessor(initializer: @AwsCdkDsl CloudWatchLogProcessor.Builder.() -> Unit = {}): CloudWatchLogProcessor = CloudWatchLogProcessor.Builder.create().apply(initializer).build()
