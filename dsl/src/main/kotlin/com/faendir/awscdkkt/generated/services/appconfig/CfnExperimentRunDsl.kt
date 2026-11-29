package com.faendir.awscdkkt.generated.services.appconfig

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appconfig.CfnExperimentRun
import software.amazon.awscdk.services.appconfig.CfnExperimentRunProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnExperimentRun(
  id: String,
  props: CfnExperimentRunProps,
  initializer: @AwsCdkDsl CfnExperimentRun.() -> Unit = {},
): CfnExperimentRun = CfnExperimentRun(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnExperimentRun(id: String, initializer: @AwsCdkDsl CfnExperimentRun.Builder.() -> Unit = {}): CfnExperimentRun = CfnExperimentRun.Builder.create(this, id).apply(initializer).build()
