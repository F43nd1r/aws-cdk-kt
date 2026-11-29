package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnStudioLifecycleConfig
import software.amazon.awscdk.services.sagemaker.CfnStudioLifecycleConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnStudioLifecycleConfig(
  id: String,
  props: CfnStudioLifecycleConfigProps,
  initializer: @AwsCdkDsl CfnStudioLifecycleConfig.() -> Unit = {},
): CfnStudioLifecycleConfig = CfnStudioLifecycleConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnStudioLifecycleConfig(id: String, initializer: @AwsCdkDsl CfnStudioLifecycleConfig.Builder.() -> Unit = {}): CfnStudioLifecycleConfig = CfnStudioLifecycleConfig.Builder.create(this, id).apply(initializer).build()
