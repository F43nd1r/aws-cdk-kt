package com.faendir.awscdkkt.generated.services.qbusiness

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.qbusiness.CfnWebExperience
import software.amazon.awscdk.services.qbusiness.CfnWebExperienceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnWebExperience(
  id: String,
  props: CfnWebExperienceProps,
  initializer: @AwsCdkDsl CfnWebExperience.() -> Unit = {},
): CfnWebExperience = CfnWebExperience(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnWebExperience(id: String, initializer: @AwsCdkDsl CfnWebExperience.Builder.() -> Unit = {}): CfnWebExperience = CfnWebExperience.Builder.create(this, id).apply(initializer).build()
