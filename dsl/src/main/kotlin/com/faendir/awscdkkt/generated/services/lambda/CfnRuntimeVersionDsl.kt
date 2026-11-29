package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.CfnRuntimeVersion
import software.amazon.awscdk.services.lambda.CfnRuntimeVersionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRuntimeVersion(
  id: String,
  props: CfnRuntimeVersionProps,
  initializer: @AwsCdkDsl CfnRuntimeVersion.() -> Unit = {},
): CfnRuntimeVersion = CfnRuntimeVersion(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRuntimeVersion(id: String, initializer: @AwsCdkDsl CfnRuntimeVersion.Builder.() -> Unit = {}): CfnRuntimeVersion = CfnRuntimeVersion.Builder.create(this, id).apply(initializer).build()
