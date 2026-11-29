package com.faendir.awscdkkt.generated.services.iot

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iot.CfnTopicRuleDestination
import software.amazon.awscdk.services.iot.CfnTopicRuleDestinationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTopicRuleDestination(id: String, initializer: @AwsCdkDsl CfnTopicRuleDestination.() -> Unit = {}): CfnTopicRuleDestination = CfnTopicRuleDestination(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTopicRuleDestination(
  id: String,
  props: CfnTopicRuleDestinationProps,
  initializer: @AwsCdkDsl CfnTopicRuleDestination.() -> Unit = {},
): CfnTopicRuleDestination = CfnTopicRuleDestination(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTopicRuleDestination(id: String, initializer: @AwsCdkDsl CfnTopicRuleDestination.Builder.() -> Unit = {}): CfnTopicRuleDestination = CfnTopicRuleDestination.Builder.create(this, id).apply(initializer).build()
