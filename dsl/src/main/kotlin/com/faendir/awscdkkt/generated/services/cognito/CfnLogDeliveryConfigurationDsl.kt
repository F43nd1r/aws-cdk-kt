package com.faendir.awscdkkt.generated.services.cognito

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cognito.CfnLogDeliveryConfiguration
import software.amazon.awscdk.services.cognito.CfnLogDeliveryConfigurationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLogDeliveryConfiguration(
  id: String,
  props: CfnLogDeliveryConfigurationProps,
  initializer: @AwsCdkDsl CfnLogDeliveryConfiguration.() -> Unit = {},
): CfnLogDeliveryConfiguration = CfnLogDeliveryConfiguration(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLogDeliveryConfiguration(id: String, initializer: @AwsCdkDsl CfnLogDeliveryConfiguration.Builder.() -> Unit = {}): CfnLogDeliveryConfiguration = CfnLogDeliveryConfiguration.Builder.create(this, id).apply(initializer).build()
