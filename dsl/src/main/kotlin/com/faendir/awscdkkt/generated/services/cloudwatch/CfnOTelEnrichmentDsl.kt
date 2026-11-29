package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnOTelEnrichment
import software.amazon.awscdk.services.cloudwatch.CfnOTelEnrichmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOTelEnrichment(id: String, initializer: @AwsCdkDsl CfnOTelEnrichment.() -> Unit = {}): CfnOTelEnrichment = CfnOTelEnrichment(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOTelEnrichment(
  id: String,
  props: CfnOTelEnrichmentProps,
  initializer: @AwsCdkDsl CfnOTelEnrichment.() -> Unit = {},
): CfnOTelEnrichment = CfnOTelEnrichment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnOTelEnrichment(id: String, initializer: @AwsCdkDsl CfnOTelEnrichment.Builder.() -> Unit = {}): CfnOTelEnrichment = CfnOTelEnrichment.Builder.create(this, id).apply(initializer).build()
