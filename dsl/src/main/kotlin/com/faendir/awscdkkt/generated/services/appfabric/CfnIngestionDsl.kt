package com.faendir.awscdkkt.generated.services.appfabric

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appfabric.CfnIngestion
import software.amazon.awscdk.services.appfabric.CfnIngestionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIngestion(
  id: String,
  props: CfnIngestionProps,
  initializer: @AwsCdkDsl CfnIngestion.() -> Unit = {},
): CfnIngestion = CfnIngestion(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIngestion(id: String, initializer: @AwsCdkDsl CfnIngestion.Builder.() -> Unit = {}): CfnIngestion = CfnIngestion.Builder.create(this, id).apply(initializer).build()
