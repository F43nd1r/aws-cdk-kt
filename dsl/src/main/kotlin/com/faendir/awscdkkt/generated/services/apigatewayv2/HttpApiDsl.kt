package com.faendir.awscdkkt.generated.services.apigatewayv2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigatewayv2.HttpApi
import software.amazon.awscdk.services.apigatewayv2.HttpApiProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.httpApi(id: String, initializer: @AwsCdkDsl HttpApi.() -> Unit = {}): HttpApi = HttpApi(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.httpApi(
  id: String,
  props: HttpApiProps,
  initializer: @AwsCdkDsl HttpApi.() -> Unit = {},
): HttpApi = HttpApi(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildHttpApi(id: String, initializer: @AwsCdkDsl HttpApi.Builder.() -> Unit = {}): HttpApi = HttpApi.Builder.create(this, id).apply(initializer).build()
