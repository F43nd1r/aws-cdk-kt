package com.faendir.awscdkkt.generated.services.quicksight

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.quicksight.CfnLimitsProfile
import software.amazon.awscdk.services.quicksight.CfnLimitsProfileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLimitsProfile(
  id: String,
  props: CfnLimitsProfileProps,
  initializer: @AwsCdkDsl CfnLimitsProfile.() -> Unit = {},
): CfnLimitsProfile = CfnLimitsProfile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLimitsProfile(id: String, initializer: @AwsCdkDsl CfnLimitsProfile.Builder.() -> Unit = {}): CfnLimitsProfile = CfnLimitsProfile.Builder.create(this, id).apply(initializer).build()
