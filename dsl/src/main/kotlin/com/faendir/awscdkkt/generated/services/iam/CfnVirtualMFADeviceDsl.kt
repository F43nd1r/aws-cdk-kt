package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.CfnVirtualMFADevice
import software.amazon.awscdk.services.iam.CfnVirtualMFADeviceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVirtualMFADevice(
  id: String,
  props: CfnVirtualMFADeviceProps,
  initializer: @AwsCdkDsl CfnVirtualMFADevice.() -> Unit = {},
): CfnVirtualMFADevice = CfnVirtualMFADevice(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVirtualMFADevice(id: String, initializer: @AwsCdkDsl CfnVirtualMFADevice.Builder.() -> Unit = {}): CfnVirtualMFADevice = CfnVirtualMFADevice.Builder.create(this, id).apply(initializer).build()
