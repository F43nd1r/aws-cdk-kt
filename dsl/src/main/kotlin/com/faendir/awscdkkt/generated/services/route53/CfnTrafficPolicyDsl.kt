package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.CfnTrafficPolicy
import software.amazon.awscdk.services.route53.CfnTrafficPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTrafficPolicy(
  id: String,
  props: CfnTrafficPolicyProps,
  initializer: @AwsCdkDsl CfnTrafficPolicy.() -> Unit = {},
): CfnTrafficPolicy = CfnTrafficPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTrafficPolicy(id: String, initializer: @AwsCdkDsl CfnTrafficPolicy.Builder.() -> Unit = {}): CfnTrafficPolicy = CfnTrafficPolicy.Builder.create(this, id).apply(initializer).build()
