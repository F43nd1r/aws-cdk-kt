package com.faendir.awscdkkt.generated.services.dynamodb

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.dynamodb.CfnTable

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildVectorIndexProperty(initializer: @AwsCdkDsl CfnTable.VectorIndexProperty.Builder.() -> Unit = {}): CfnTable.VectorIndexProperty = CfnTable.VectorIndexProperty.Builder().apply(initializer).build()
