package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.RestApi
import software.amazon.awscdk.services.apigateway.RestApiProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.restApi(id: String, initializer: @AwsCdkDsl RestApi.() -> Unit = {}): RestApi = RestApi(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.restApi(
  id: String,
  props: RestApiProps,
  initializer: @AwsCdkDsl RestApi.() -> Unit = {},
): RestApi = RestApi(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildRestApi(id: String, initializer: @AwsCdkDsl RestApi.Builder.() -> Unit = {}): RestApi = RestApi.Builder.create(this, id).apply(initializer).build()
