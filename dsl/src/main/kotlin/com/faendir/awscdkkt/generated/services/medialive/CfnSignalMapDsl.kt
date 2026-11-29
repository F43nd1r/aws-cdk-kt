package com.faendir.awscdkkt.generated.services.medialive

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.medialive.CfnSignalMap
import software.amazon.awscdk.services.medialive.CfnSignalMapProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSignalMap(
  id: String,
  props: CfnSignalMapProps,
  initializer: @AwsCdkDsl CfnSignalMap.() -> Unit = {},
): CfnSignalMap = CfnSignalMap(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSignalMap(id: String, initializer: @AwsCdkDsl CfnSignalMap.Builder.() -> Unit = {}): CfnSignalMap = CfnSignalMap.Builder.create(this, id).apply(initializer).build()
