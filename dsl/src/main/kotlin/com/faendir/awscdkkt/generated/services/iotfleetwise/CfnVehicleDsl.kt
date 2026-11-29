package com.faendir.awscdkkt.generated.services.iotfleetwise

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iotfleetwise.CfnVehicle
import software.amazon.awscdk.services.iotfleetwise.CfnVehicleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVehicle(
  id: String,
  props: CfnVehicleProps,
  initializer: @AwsCdkDsl CfnVehicle.() -> Unit = {},
): CfnVehicle = CfnVehicle(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVehicle(id: String, initializer: @AwsCdkDsl CfnVehicle.Builder.() -> Unit = {}): CfnVehicle = CfnVehicle.Builder.create(this, id).apply(initializer).build()
