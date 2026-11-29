package com.faendir.awscdkkt.generated.services.elasticloadbalancingv2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.elasticloadbalancingv2.ApplicationListener
import software.amazon.awscdk.services.elasticloadbalancingv2.ApplicationListenerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.applicationListener(
  id: String,
  props: ApplicationListenerProps,
  initializer: @AwsCdkDsl ApplicationListener.() -> Unit = {},
): ApplicationListener = ApplicationListener(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildApplicationListener(id: String, initializer: @AwsCdkDsl ApplicationListener.Builder.() -> Unit = {}): ApplicationListener = ApplicationListener.Builder.create(this, id).apply(initializer).build()
