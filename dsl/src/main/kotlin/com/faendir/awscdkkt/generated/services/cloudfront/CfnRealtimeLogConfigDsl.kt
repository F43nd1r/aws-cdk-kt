package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.CfnRealtimeLogConfig
import software.amazon.awscdk.services.cloudfront.CfnRealtimeLogConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRealtimeLogConfig(
  id: String,
  props: CfnRealtimeLogConfigProps,
  initializer: @AwsCdkDsl CfnRealtimeLogConfig.() -> Unit = {},
): CfnRealtimeLogConfig = CfnRealtimeLogConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRealtimeLogConfig(id: String, initializer: @AwsCdkDsl CfnRealtimeLogConfig.Builder.() -> Unit = {}): CfnRealtimeLogConfig = CfnRealtimeLogConfig.Builder.create(this, id).apply(initializer).build()
