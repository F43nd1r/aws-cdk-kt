package com.faendir.awscdkkt.generated.alexa.ask

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.alexa.ask.CfnSkill
import software.amazon.awscdk.alexa.ask.CfnSkillProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSkill(
  id: String,
  props: CfnSkillProps,
  initializer: @AwsCdkDsl CfnSkill.() -> Unit = {},
): CfnSkill = CfnSkill(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSkill(id: String, initializer: @AwsCdkDsl CfnSkill.Builder.() -> Unit = {}): CfnSkill = CfnSkill.Builder.create(this, id).apply(initializer).build()
