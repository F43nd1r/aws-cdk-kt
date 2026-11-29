package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.CfnRuntimeAlias
import software.amazon.awscdk.services.lambda.CfnRuntimeAliasProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRuntimeAlias(
  id: String,
  props: CfnRuntimeAliasProps,
  initializer: @AwsCdkDsl CfnRuntimeAlias.() -> Unit = {},
): CfnRuntimeAlias = CfnRuntimeAlias(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRuntimeAlias(id: String, initializer: @AwsCdkDsl CfnRuntimeAlias.Builder.() -> Unit = {}): CfnRuntimeAlias = CfnRuntimeAlias.Builder.create(this, id).apply(initializer).build()
