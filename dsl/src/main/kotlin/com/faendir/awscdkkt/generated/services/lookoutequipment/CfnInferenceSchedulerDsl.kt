package com.faendir.awscdkkt.generated.services.lookoutequipment

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lookoutequipment.CfnInferenceScheduler
import software.amazon.awscdk.services.lookoutequipment.CfnInferenceSchedulerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInferenceScheduler(
  id: String,
  props: CfnInferenceSchedulerProps,
  initializer: @AwsCdkDsl CfnInferenceScheduler.() -> Unit = {},
): CfnInferenceScheduler = CfnInferenceScheduler(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnInferenceScheduler(id: String, initializer: @AwsCdkDsl CfnInferenceScheduler.Builder.() -> Unit = {}): CfnInferenceScheduler = CfnInferenceScheduler.Builder.create(this, id).apply(initializer).build()
