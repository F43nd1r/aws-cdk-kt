package com.faendir.awscdkkt.generated.services.chime

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.chime.CfnVoiceConnector
import software.amazon.awscdk.services.chime.CfnVoiceConnectorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVoiceConnector(
  id: String,
  props: CfnVoiceConnectorProps,
  initializer: @AwsCdkDsl CfnVoiceConnector.() -> Unit = {},
): CfnVoiceConnector = CfnVoiceConnector(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVoiceConnector(id: String, initializer: @AwsCdkDsl CfnVoiceConnector.Builder.() -> Unit = {}): CfnVoiceConnector = CfnVoiceConnector.Builder.create(this, id).apply(initializer).build()
