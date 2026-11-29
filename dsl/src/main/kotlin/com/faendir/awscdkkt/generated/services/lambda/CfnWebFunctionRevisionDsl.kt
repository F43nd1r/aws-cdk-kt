package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.CfnWebFunctionRevision
import software.amazon.awscdk.services.lambda.CfnWebFunctionRevisionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnWebFunctionRevision(
  id: String,
  props: CfnWebFunctionRevisionProps,
  initializer: @AwsCdkDsl CfnWebFunctionRevision.() -> Unit = {},
): CfnWebFunctionRevision = CfnWebFunctionRevision(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnWebFunctionRevision(id: String, initializer: @AwsCdkDsl CfnWebFunctionRevision.Builder.() -> Unit = {}): CfnWebFunctionRevision = CfnWebFunctionRevision.Builder.create(this, id).apply(initializer).build()
