package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.CfnQueryLoggingConfig
import software.amazon.awscdk.services.route53.CfnQueryLoggingConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnQueryLoggingConfig(
  id: String,
  props: CfnQueryLoggingConfigProps,
  initializer: @AwsCdkDsl CfnQueryLoggingConfig.() -> Unit = {},
): CfnQueryLoggingConfig = CfnQueryLoggingConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnQueryLoggingConfig(id: String, initializer: @AwsCdkDsl CfnQueryLoggingConfig.Builder.() -> Unit = {}): CfnQueryLoggingConfig = CfnQueryLoggingConfig.Builder.create(this, id).apply(initializer).build()
