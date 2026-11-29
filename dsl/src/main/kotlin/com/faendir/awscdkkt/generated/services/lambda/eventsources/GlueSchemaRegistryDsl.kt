package com.faendir.awscdkkt.generated.services.lambda.eventsources

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.lambda.eventsources.GlueSchemaRegistry

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildGlueSchemaRegistry(initializer: @AwsCdkDsl GlueSchemaRegistry.Builder.() -> Unit = {}): GlueSchemaRegistry = GlueSchemaRegistry.Builder.create().apply(initializer).build()
