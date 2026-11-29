package com.faendir.awscdkkt.generated.services.apigatewayv2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigatewayv2.RateLimitedApiKey
import software.amazon.awscdk.services.apigatewayv2.RateLimitedApiKeyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.rateLimitedApiKey(id: String, initializer: @AwsCdkDsl RateLimitedApiKey.() -> Unit = {}): RateLimitedApiKey = RateLimitedApiKey(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.rateLimitedApiKey(
  id: String,
  props: RateLimitedApiKeyProps,
  initializer: @AwsCdkDsl RateLimitedApiKey.() -> Unit = {},
): RateLimitedApiKey = RateLimitedApiKey(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildRateLimitedApiKey(id: String, initializer: @AwsCdkDsl RateLimitedApiKey.Builder.() -> Unit = {}): RateLimitedApiKey = RateLimitedApiKey.Builder.create(this, id).apply(initializer).build()
