package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnDeviceFleet
import software.amazon.awscdk.services.sagemaker.CfnDeviceFleetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDeviceFleet(
  id: String,
  props: CfnDeviceFleetProps,
  initializer: @AwsCdkDsl CfnDeviceFleet.() -> Unit = {},
): CfnDeviceFleet = CfnDeviceFleet(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDeviceFleet(id: String, initializer: @AwsCdkDsl CfnDeviceFleet.Builder.() -> Unit = {}): CfnDeviceFleet = CfnDeviceFleet.Builder.create(this, id).apply(initializer).build()
