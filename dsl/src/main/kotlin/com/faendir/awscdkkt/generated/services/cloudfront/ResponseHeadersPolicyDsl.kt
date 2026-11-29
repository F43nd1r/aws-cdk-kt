package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.ResponseHeadersPolicy
import software.amazon.awscdk.services.cloudfront.ResponseHeadersPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.responseHeadersPolicy(id: String, initializer: @AwsCdkDsl ResponseHeadersPolicy.() -> Unit = {}): ResponseHeadersPolicy = ResponseHeadersPolicy(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.responseHeadersPolicy(
  id: String,
  props: ResponseHeadersPolicyProps,
  initializer: @AwsCdkDsl ResponseHeadersPolicy.() -> Unit = {},
): ResponseHeadersPolicy = ResponseHeadersPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildResponseHeadersPolicy(id: String, initializer: @AwsCdkDsl ResponseHeadersPolicy.Builder.() -> Unit = {}): ResponseHeadersPolicy = ResponseHeadersPolicy.Builder.create(this, id).apply(initializer).build()
