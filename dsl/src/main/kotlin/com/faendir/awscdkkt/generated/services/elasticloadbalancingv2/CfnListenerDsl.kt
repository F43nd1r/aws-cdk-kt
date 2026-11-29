package com.faendir.awscdkkt.generated.services.elasticloadbalancingv2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.elasticloadbalancingv2.CfnListener
import software.amazon.awscdk.services.elasticloadbalancingv2.CfnListenerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnListener(
  id: String,
  props: CfnListenerProps,
  initializer: @AwsCdkDsl CfnListener.() -> Unit = {},
): CfnListener = CfnListener(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnListener(id: String, initializer: @AwsCdkDsl CfnListener.Builder.() -> Unit = {}): CfnListener = CfnListener.Builder.create(this, id).apply(initializer).build()
