package com.faendir.awscdkkt.generated.services.dynamodb

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.dynamodb.KeySchema

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildKeySchema(initializer: @AwsCdkDsl KeySchema.Builder.() -> Unit = {}): KeySchema = KeySchema.Builder().apply(initializer).build()
