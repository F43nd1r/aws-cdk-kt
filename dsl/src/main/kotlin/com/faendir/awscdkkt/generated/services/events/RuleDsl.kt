package com.faendir.awscdkkt.generated.services.events

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.events.Rule
import software.amazon.awscdk.services.events.RuleProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.rule(id: String, initializer: @AwsCdkDsl Rule.() -> Unit = {}): Rule = Rule(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.rule(
  id: String,
  props: RuleProps,
  initializer: @AwsCdkDsl Rule.() -> Unit = {},
): Rule = Rule(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildRule(id: String, initializer: @AwsCdkDsl Rule.Builder.() -> Unit = {}): Rule = Rule.Builder.create(this, id).apply(initializer).build()
