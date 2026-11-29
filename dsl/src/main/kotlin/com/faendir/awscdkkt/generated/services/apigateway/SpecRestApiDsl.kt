package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.SpecRestApi
import software.amazon.awscdk.services.apigateway.SpecRestApiProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.specRestApi(
  id: String,
  props: SpecRestApiProps,
  initializer: @AwsCdkDsl SpecRestApi.() -> Unit = {},
): SpecRestApi = SpecRestApi(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildSpecRestApi(id: String, initializer: @AwsCdkDsl SpecRestApi.Builder.() -> Unit = {}): SpecRestApi = SpecRestApi.Builder.create(this, id).apply(initializer).build()
