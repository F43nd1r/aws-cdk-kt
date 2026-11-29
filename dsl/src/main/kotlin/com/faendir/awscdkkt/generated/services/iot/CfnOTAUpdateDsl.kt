package com.faendir.awscdkkt.generated.services.iot

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iot.CfnOTAUpdate
import software.amazon.awscdk.services.iot.CfnOTAUpdateProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOTAUpdate(
  id: String,
  props: CfnOTAUpdateProps,
  initializer: @AwsCdkDsl CfnOTAUpdate.() -> Unit = {},
): CfnOTAUpdate = CfnOTAUpdate(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnOTAUpdate(id: String, initializer: @AwsCdkDsl CfnOTAUpdate.Builder.() -> Unit = {}): CfnOTAUpdate = CfnOTAUpdate.Builder.create(this, id).apply(initializer).build()
