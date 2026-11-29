package com.faendir.awscdkkt.generated.services.scheduler.targets

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.kinesisfirehose.IDeliveryStream
import software.amazon.awscdk.services.scheduler.targets.FirehosePutRecord

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildFirehosePutRecord(deliveryStream: IDeliveryStream, initializer: @AwsCdkDsl FirehosePutRecord.Builder.() -> Unit = {}): FirehosePutRecord = FirehosePutRecord.Builder.create(deliveryStream).apply(initializer).build()
