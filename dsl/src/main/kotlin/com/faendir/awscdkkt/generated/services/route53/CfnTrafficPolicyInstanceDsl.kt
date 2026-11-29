package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.CfnTrafficPolicyInstance
import software.amazon.awscdk.services.route53.CfnTrafficPolicyInstanceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTrafficPolicyInstance(
  id: String,
  props: CfnTrafficPolicyInstanceProps,
  initializer: @AwsCdkDsl CfnTrafficPolicyInstance.() -> Unit = {},
): CfnTrafficPolicyInstance = CfnTrafficPolicyInstance(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTrafficPolicyInstance(id: String, initializer: @AwsCdkDsl CfnTrafficPolicyInstance.Builder.() -> Unit = {}): CfnTrafficPolicyInstance = CfnTrafficPolicyInstance.Builder.create(this, id).apply(initializer).build()
