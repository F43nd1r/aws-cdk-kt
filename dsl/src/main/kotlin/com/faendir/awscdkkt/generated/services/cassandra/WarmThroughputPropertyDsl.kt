package com.faendir.awscdkkt.generated.services.cassandra

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.cassandra.CfnTable

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildWarmThroughputProperty(initializer: @AwsCdkDsl CfnTable.WarmThroughputProperty.Builder.() -> Unit = {}): CfnTable.WarmThroughputProperty = CfnTable.WarmThroughputProperty.Builder().apply(initializer).build()
