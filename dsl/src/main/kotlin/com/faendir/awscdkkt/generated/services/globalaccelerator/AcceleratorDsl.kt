package com.faendir.awscdkkt.generated.services.globalaccelerator

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.globalaccelerator.Accelerator
import software.amazon.awscdk.services.globalaccelerator.AcceleratorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.accelerator(id: String, initializer: @AwsCdkDsl Accelerator.() -> Unit = {}): Accelerator = Accelerator(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.accelerator(
  id: String,
  props: AcceleratorProps,
  initializer: @AwsCdkDsl Accelerator.() -> Unit = {},
): Accelerator = Accelerator(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildAccelerator(id: String, initializer: @AwsCdkDsl Accelerator.Builder.() -> Unit = {}): Accelerator = Accelerator.Builder.create(this, id).apply(initializer).build()
