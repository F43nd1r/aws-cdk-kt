package com.faendir.awscdkkt.generated.services.lambda

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lambda.CodeSigningConfig
import software.amazon.awscdk.services.lambda.CodeSigningConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.codeSigningConfig(
  id: String,
  props: CodeSigningConfigProps,
  initializer: @AwsCdkDsl CodeSigningConfig.() -> Unit = {},
): CodeSigningConfig = CodeSigningConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCodeSigningConfig(id: String, initializer: @AwsCdkDsl CodeSigningConfig.Builder.() -> Unit = {}): CodeSigningConfig = CodeSigningConfig.Builder.create(this, id).apply(initializer).build()
