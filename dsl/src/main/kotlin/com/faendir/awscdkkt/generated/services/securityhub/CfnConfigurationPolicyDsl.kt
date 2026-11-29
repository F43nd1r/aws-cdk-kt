package com.faendir.awscdkkt.generated.services.securityhub

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.securityhub.CfnConfigurationPolicy
import software.amazon.awscdk.services.securityhub.CfnConfigurationPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnConfigurationPolicy(
  id: String,
  props: CfnConfigurationPolicyProps,
  initializer: @AwsCdkDsl CfnConfigurationPolicy.() -> Unit = {},
): CfnConfigurationPolicy = CfnConfigurationPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnConfigurationPolicy(id: String, initializer: @AwsCdkDsl CfnConfigurationPolicy.Builder.() -> Unit = {}): CfnConfigurationPolicy = CfnConfigurationPolicy.Builder.create(this, id).apply(initializer).build()
