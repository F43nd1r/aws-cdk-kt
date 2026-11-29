package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnNotebookInstanceLifecycleConfig
import software.amazon.awscdk.services.sagemaker.CfnNotebookInstanceLifecycleConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnNotebookInstanceLifecycleConfig(id: String, initializer: @AwsCdkDsl CfnNotebookInstanceLifecycleConfig.() -> Unit = {}): CfnNotebookInstanceLifecycleConfig = CfnNotebookInstanceLifecycleConfig(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnNotebookInstanceLifecycleConfig(
  id: String,
  props: CfnNotebookInstanceLifecycleConfigProps,
  initializer: @AwsCdkDsl CfnNotebookInstanceLifecycleConfig.() -> Unit = {},
): CfnNotebookInstanceLifecycleConfig = CfnNotebookInstanceLifecycleConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnNotebookInstanceLifecycleConfig(id: String, initializer: @AwsCdkDsl CfnNotebookInstanceLifecycleConfig.Builder.() -> Unit = {}): CfnNotebookInstanceLifecycleConfig = CfnNotebookInstanceLifecycleConfig.Builder.create(this, id).apply(initializer).build()
