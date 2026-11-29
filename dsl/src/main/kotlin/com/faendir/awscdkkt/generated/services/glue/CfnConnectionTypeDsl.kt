package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.CfnConnectionType
import software.amazon.awscdk.services.glue.CfnConnectionTypeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnConnectionType(
  id: String,
  props: CfnConnectionTypeProps,
  initializer: @AwsCdkDsl CfnConnectionType.() -> Unit = {},
): CfnConnectionType = CfnConnectionType(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnConnectionType(id: String, initializer: @AwsCdkDsl CfnConnectionType.Builder.() -> Unit = {}): CfnConnectionType = CfnConnectionType.Builder.create(this, id).apply(initializer).build()
