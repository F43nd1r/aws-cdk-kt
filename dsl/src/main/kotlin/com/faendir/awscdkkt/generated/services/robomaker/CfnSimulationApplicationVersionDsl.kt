package com.faendir.awscdkkt.generated.services.robomaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.robomaker.CfnSimulationApplicationVersion
import software.amazon.awscdk.services.robomaker.CfnSimulationApplicationVersionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSimulationApplicationVersion(
  id: String,
  props: CfnSimulationApplicationVersionProps,
  initializer: @AwsCdkDsl CfnSimulationApplicationVersion.() -> Unit = {},
): CfnSimulationApplicationVersion = CfnSimulationApplicationVersion(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSimulationApplicationVersion(id: String, initializer: @AwsCdkDsl CfnSimulationApplicationVersion.Builder.() -> Unit = {}): CfnSimulationApplicationVersion = CfnSimulationApplicationVersion.Builder.create(this, id).apply(initializer).build()
