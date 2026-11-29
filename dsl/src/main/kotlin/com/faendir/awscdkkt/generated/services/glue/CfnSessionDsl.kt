package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.CfnSession
import software.amazon.awscdk.services.glue.CfnSessionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSession(
  id: String,
  props: CfnSessionProps,
  initializer: @AwsCdkDsl CfnSession.() -> Unit = {},
): CfnSession = CfnSession(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSession(id: String, initializer: @AwsCdkDsl CfnSession.Builder.() -> Unit = {}): CfnSession = CfnSession.Builder.create(this, id).apply(initializer).build()
