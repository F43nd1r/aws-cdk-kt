package com.faendir.awscdkkt.generated.services.cloudfront.origins

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.RestApiBase
import software.amazon.awscdk.services.cloudfront.origins.RestApiOrigin

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildRestApiOrigin(restApi: RestApiBase, initializer: @AwsCdkDsl RestApiOrigin.Builder.() -> Unit = {}): RestApiOrigin = RestApiOrigin.Builder.create(restApi).apply(initializer).build()
