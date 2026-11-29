package com.faendir.awscdkkt.generated.services.kinesisfirehose

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.kinesisfirehose.DeliveryStream
import software.amazon.awscdk.services.kinesisfirehose.DeliveryStreamProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.deliveryStream(
  id: String,
  props: DeliveryStreamProps,
  initializer: @AwsCdkDsl DeliveryStream.() -> Unit = {},
): DeliveryStream = DeliveryStream(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildDeliveryStream(id: String, initializer: @AwsCdkDsl DeliveryStream.Builder.() -> Unit = {}): DeliveryStream = DeliveryStream.Builder.create(this, id).apply(initializer).build()
