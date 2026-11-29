package com.faendir.awscdkkt.generated.services.appmesh

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.appmesh.GrpcRetryPolicy

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildGrpcRetryPolicy(initializer: @AwsCdkDsl GrpcRetryPolicy.Builder.() -> Unit = {}): GrpcRetryPolicy = GrpcRetryPolicy.Builder().apply(initializer).build()
