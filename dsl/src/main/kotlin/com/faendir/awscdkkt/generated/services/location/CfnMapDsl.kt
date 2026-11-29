package com.faendir.awscdkkt.generated.services.location

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.location.CfnMap
import software.amazon.awscdk.services.location.CfnMapProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnMap(
  id: String,
  props: CfnMapProps,
  initializer: @AwsCdkDsl CfnMap.() -> Unit = {},
): CfnMap = CfnMap(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnMap(id: String, initializer: @AwsCdkDsl CfnMap.Builder.() -> Unit = {}): CfnMap = CfnMap.Builder.create(this, id).apply(initializer).build()
