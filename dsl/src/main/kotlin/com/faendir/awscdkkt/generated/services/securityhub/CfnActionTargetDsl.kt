package com.faendir.awscdkkt.generated.services.securityhub

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.securityhub.CfnActionTarget
import software.amazon.awscdk.services.securityhub.CfnActionTargetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnActionTarget(
  id: String,
  props: CfnActionTargetProps,
  initializer: @AwsCdkDsl CfnActionTarget.() -> Unit = {},
): CfnActionTarget = CfnActionTarget(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnActionTarget(id: String, initializer: @AwsCdkDsl CfnActionTarget.Builder.() -> Unit = {}): CfnActionTarget = CfnActionTarget.Builder.create(this, id).apply(initializer).build()
