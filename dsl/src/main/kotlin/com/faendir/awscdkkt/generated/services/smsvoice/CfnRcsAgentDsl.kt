package com.faendir.awscdkkt.generated.services.smsvoice

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.smsvoice.CfnRcsAgent
import software.amazon.awscdk.services.smsvoice.CfnRcsAgentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRcsAgent(id: String, initializer: @AwsCdkDsl CfnRcsAgent.() -> Unit = {}): CfnRcsAgent = CfnRcsAgent(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRcsAgent(
  id: String,
  props: CfnRcsAgentProps,
  initializer: @AwsCdkDsl CfnRcsAgent.() -> Unit = {},
): CfnRcsAgent = CfnRcsAgent(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRcsAgent(id: String, initializer: @AwsCdkDsl CfnRcsAgent.Builder.() -> Unit = {}): CfnRcsAgent = CfnRcsAgent.Builder.create(this, id).apply(initializer).build()
