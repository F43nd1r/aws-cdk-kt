package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.CfnApiKey
import software.amazon.awscdk.services.apigateway.CfnApiKeyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnApiKey(id: String, initializer: @AwsCdkDsl CfnApiKey.() -> Unit = {}): CfnApiKey = CfnApiKey(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnApiKey(
  id: String,
  props: CfnApiKeyProps,
  initializer: @AwsCdkDsl CfnApiKey.() -> Unit = {},
): CfnApiKey = CfnApiKey(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnApiKey(id: String, initializer: @AwsCdkDsl CfnApiKey.Builder.() -> Unit = {}): CfnApiKey = CfnApiKey.Builder.create(this, id).apply(initializer).build()
