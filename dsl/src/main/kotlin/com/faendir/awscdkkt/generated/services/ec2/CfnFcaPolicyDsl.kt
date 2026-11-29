package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnFcaPolicy
import software.amazon.awscdk.services.ec2.CfnFcaPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFcaPolicy(
  id: String,
  props: CfnFcaPolicyProps,
  initializer: @AwsCdkDsl CfnFcaPolicy.() -> Unit = {},
): CfnFcaPolicy = CfnFcaPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFcaPolicy(id: String, initializer: @AwsCdkDsl CfnFcaPolicy.Builder.() -> Unit = {}): CfnFcaPolicy = CfnFcaPolicy.Builder.create(this, id).apply(initializer).build()
