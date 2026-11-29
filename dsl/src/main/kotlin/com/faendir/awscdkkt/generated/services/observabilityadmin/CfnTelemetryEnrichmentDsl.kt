package com.faendir.awscdkkt.generated.services.observabilityadmin

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.observabilityadmin.CfnTelemetryEnrichment
import software.amazon.awscdk.services.observabilityadmin.CfnTelemetryEnrichmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTelemetryEnrichment(
  id: String,
  props: CfnTelemetryEnrichmentProps,
  initializer: @AwsCdkDsl CfnTelemetryEnrichment.() -> Unit = {},
): CfnTelemetryEnrichment = CfnTelemetryEnrichment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTelemetryEnrichment(id: String, initializer: @AwsCdkDsl CfnTelemetryEnrichment.Builder.() -> Unit = {}): CfnTelemetryEnrichment = CfnTelemetryEnrichment.Builder.create(this, id).apply(initializer).build()
