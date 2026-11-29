package com.faendir.awscdkkt.generated.services.appintegrations

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appintegrations.CfnDataIntegration
import software.amazon.awscdk.services.appintegrations.CfnDataIntegrationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDataIntegration(
  id: String,
  props: CfnDataIntegrationProps,
  initializer: @AwsCdkDsl CfnDataIntegration.() -> Unit = {},
): CfnDataIntegration = CfnDataIntegration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDataIntegration(id: String, initializer: @AwsCdkDsl CfnDataIntegration.Builder.() -> Unit = {}): CfnDataIntegration = CfnDataIntegration.Builder.create(this, id).apply(initializer).build()
