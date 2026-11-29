package com.faendir.awscdkkt.generated.services.dynamodb

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.dynamodb.StreamGrants

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildStreamGrants(initializer: @AwsCdkDsl StreamGrants.Builder.() -> Unit = {}): StreamGrants = StreamGrants.Builder.create().apply(initializer).build()
