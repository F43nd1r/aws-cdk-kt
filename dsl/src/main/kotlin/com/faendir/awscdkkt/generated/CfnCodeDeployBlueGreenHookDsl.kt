package com.faendir.awscdkkt.generated

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.CfnCodeDeployBlueGreenHook
import software.amazon.awscdk.CfnCodeDeployBlueGreenHookProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCodeDeployBlueGreenHook(
  id: String,
  props: CfnCodeDeployBlueGreenHookProps,
  initializer: @AwsCdkDsl CfnCodeDeployBlueGreenHook.() -> Unit = {},
): CfnCodeDeployBlueGreenHook = CfnCodeDeployBlueGreenHook(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCodeDeployBlueGreenHook(id: String, initializer: @AwsCdkDsl CfnCodeDeployBlueGreenHook.Builder.() -> Unit = {}): CfnCodeDeployBlueGreenHook = CfnCodeDeployBlueGreenHook.Builder.create(this, id).apply(initializer).build()
