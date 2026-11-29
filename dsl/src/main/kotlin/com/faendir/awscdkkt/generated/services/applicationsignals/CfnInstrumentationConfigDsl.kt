package com.faendir.awscdkkt.generated.services.applicationsignals

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.applicationsignals.CfnInstrumentationConfig
import software.amazon.awscdk.services.applicationsignals.CfnInstrumentationConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInstrumentationConfig(
  id: String,
  props: CfnInstrumentationConfigProps,
  initializer: @AwsCdkDsl CfnInstrumentationConfig.() -> Unit = {},
): CfnInstrumentationConfig = CfnInstrumentationConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnInstrumentationConfig(id: String, initializer: @AwsCdkDsl CfnInstrumentationConfig.Builder.() -> Unit = {}): CfnInstrumentationConfig = CfnInstrumentationConfig.Builder.create(this, id).apply(initializer).build()
