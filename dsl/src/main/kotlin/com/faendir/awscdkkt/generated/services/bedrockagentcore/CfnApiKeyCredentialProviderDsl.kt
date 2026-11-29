package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.CfnApiKeyCredentialProvider
import software.amazon.awscdk.services.bedrockagentcore.CfnApiKeyCredentialProviderProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnApiKeyCredentialProvider(
  id: String,
  props: CfnApiKeyCredentialProviderProps,
  initializer: @AwsCdkDsl CfnApiKeyCredentialProvider.() -> Unit = {},
): CfnApiKeyCredentialProvider = CfnApiKeyCredentialProvider(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnApiKeyCredentialProvider(id: String, initializer: @AwsCdkDsl CfnApiKeyCredentialProvider.Builder.() -> Unit = {}): CfnApiKeyCredentialProvider = CfnApiKeyCredentialProvider.Builder.create(this, id).apply(initializer).build()
