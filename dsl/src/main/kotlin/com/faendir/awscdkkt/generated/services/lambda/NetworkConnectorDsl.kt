package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.NetworkConnector
import software.amazon.awscdk.services.lambda.NetworkConnectorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.networkConnector(
  id: String,
  props: NetworkConnectorProps,
  initializer: @AwsCdkDsl NetworkConnector.() -> Unit = {},
): NetworkConnector = NetworkConnector(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildNetworkConnector(id: String, initializer: @AwsCdkDsl NetworkConnector.Builder.() -> Unit = {}): NetworkConnector = NetworkConnector.Builder.create(this, id).apply(initializer).build()
