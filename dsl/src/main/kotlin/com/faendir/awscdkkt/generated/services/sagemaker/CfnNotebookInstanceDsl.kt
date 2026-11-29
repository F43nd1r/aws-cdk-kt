package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnNotebookInstance
import software.amazon.awscdk.services.sagemaker.CfnNotebookInstanceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnNotebookInstance(
  id: String,
  props: CfnNotebookInstanceProps,
  initializer: @AwsCdkDsl CfnNotebookInstance.() -> Unit = {},
): CfnNotebookInstance = CfnNotebookInstance(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnNotebookInstance(id: String, initializer: @AwsCdkDsl CfnNotebookInstance.Builder.() -> Unit = {}): CfnNotebookInstance = CfnNotebookInstance.Builder.create(this, id).apply(initializer).build()
