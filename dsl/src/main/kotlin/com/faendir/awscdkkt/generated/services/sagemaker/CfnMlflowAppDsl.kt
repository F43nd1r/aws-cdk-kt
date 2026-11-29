package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnMlflowApp
import software.amazon.awscdk.services.sagemaker.CfnMlflowAppProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnMlflowApp(
  id: String,
  props: CfnMlflowAppProps,
  initializer: @AwsCdkDsl CfnMlflowApp.() -> Unit = {},
): CfnMlflowApp = CfnMlflowApp(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnMlflowApp(id: String, initializer: @AwsCdkDsl CfnMlflowApp.Builder.() -> Unit = {}): CfnMlflowApp = CfnMlflowApp.Builder.create(this, id).apply(initializer).build()
