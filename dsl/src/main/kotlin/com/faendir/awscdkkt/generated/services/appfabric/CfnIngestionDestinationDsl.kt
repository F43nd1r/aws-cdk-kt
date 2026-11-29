package com.faendir.awscdkkt.generated.services.appfabric

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appfabric.CfnIngestionDestination
import software.amazon.awscdk.services.appfabric.CfnIngestionDestinationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIngestionDestination(
  id: String,
  props: CfnIngestionDestinationProps,
  initializer: @AwsCdkDsl CfnIngestionDestination.() -> Unit = {},
): CfnIngestionDestination = CfnIngestionDestination(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIngestionDestination(id: String, initializer: @AwsCdkDsl CfnIngestionDestination.Builder.() -> Unit = {}): CfnIngestionDestination = CfnIngestionDestination.Builder.create(this, id).apply(initializer).build()
