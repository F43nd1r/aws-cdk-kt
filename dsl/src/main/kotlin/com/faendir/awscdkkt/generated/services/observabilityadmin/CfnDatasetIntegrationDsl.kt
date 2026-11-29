package com.faendir.awscdkkt.generated.services.observabilityadmin

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.observabilityadmin.CfnDatasetIntegration
import software.amazon.awscdk.services.observabilityadmin.CfnDatasetIntegrationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDatasetIntegration(
  id: String,
  props: CfnDatasetIntegrationProps,
  initializer: @AwsCdkDsl CfnDatasetIntegration.() -> Unit = {},
): CfnDatasetIntegration = CfnDatasetIntegration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDatasetIntegration(id: String, initializer: @AwsCdkDsl CfnDatasetIntegration.Builder.() -> Unit = {}): CfnDatasetIntegration = CfnDatasetIntegration.Builder.create(this, id).apply(initializer).build()
