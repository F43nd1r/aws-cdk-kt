package com.faendir.awscdkkt.generated.interfaces.kafkaconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.kafkaconnect.ConnectorReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildConnectorReference(initializer: @AwsCdkDsl ConnectorReference.Builder.() -> Unit = {}): ConnectorReference = ConnectorReference.Builder().apply(initializer).build()
