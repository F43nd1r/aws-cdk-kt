package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.CfnOriginRequestPolicy
import software.amazon.awscdk.services.cloudfront.CfnOriginRequestPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOriginRequestPolicy(
  id: String,
  props: CfnOriginRequestPolicyProps,
  initializer: @AwsCdkDsl CfnOriginRequestPolicy.() -> Unit = {},
): CfnOriginRequestPolicy = CfnOriginRequestPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnOriginRequestPolicy(id: String, initializer: @AwsCdkDsl CfnOriginRequestPolicy.Builder.() -> Unit = {}): CfnOriginRequestPolicy = CfnOriginRequestPolicy.Builder.create(this, id).apply(initializer).build()
