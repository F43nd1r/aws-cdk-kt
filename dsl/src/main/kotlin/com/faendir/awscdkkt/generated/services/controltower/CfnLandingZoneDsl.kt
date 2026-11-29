package com.faendir.awscdkkt.generated.services.controltower

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.controltower.CfnLandingZone
import software.amazon.awscdk.services.controltower.CfnLandingZoneProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLandingZone(
  id: String,
  props: CfnLandingZoneProps,
  initializer: @AwsCdkDsl CfnLandingZone.() -> Unit = {},
): CfnLandingZone = CfnLandingZone(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLandingZone(id: String, initializer: @AwsCdkDsl CfnLandingZone.Builder.() -> Unit = {}): CfnLandingZone = CfnLandingZone.Builder.create(this, id).apply(initializer).build()
