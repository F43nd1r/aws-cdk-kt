package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.CfnResponseHeadersPolicy
import software.amazon.awscdk.services.cloudfront.CfnResponseHeadersPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResponseHeadersPolicy(
  id: String,
  props: CfnResponseHeadersPolicyProps,
  initializer: @AwsCdkDsl CfnResponseHeadersPolicy.() -> Unit = {},
): CfnResponseHeadersPolicy = CfnResponseHeadersPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnResponseHeadersPolicy(id: String, initializer: @AwsCdkDsl CfnResponseHeadersPolicy.Builder.() -> Unit = {}): CfnResponseHeadersPolicy = CfnResponseHeadersPolicy.Builder.create(this, id).apply(initializer).build()
