package com.faendir.awscdkkt.generated.services.amplifyuibuilder

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.amplifyuibuilder.CfnForm
import software.amazon.awscdk.services.amplifyuibuilder.CfnFormProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnForm(id: String, initializer: @AwsCdkDsl CfnForm.() -> Unit = {}): CfnForm = CfnForm(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnForm(
  id: String,
  props: CfnFormProps,
  initializer: @AwsCdkDsl CfnForm.() -> Unit = {},
): CfnForm = CfnForm(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnForm(id: String, initializer: @AwsCdkDsl CfnForm.Builder.() -> Unit = {}): CfnForm = CfnForm.Builder.create(this, id).apply(initializer).build()
