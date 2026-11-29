package com.faendir.awscdkkt.generated.services.route53recoveryreadiness

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53recoveryreadiness.CfnReadinessCheck
import software.amazon.awscdk.services.route53recoveryreadiness.CfnReadinessCheckProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnReadinessCheck(id: String, initializer: @AwsCdkDsl CfnReadinessCheck.() -> Unit = {}): CfnReadinessCheck = CfnReadinessCheck(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnReadinessCheck(
  id: String,
  props: CfnReadinessCheckProps,
  initializer: @AwsCdkDsl CfnReadinessCheck.() -> Unit = {},
): CfnReadinessCheck = CfnReadinessCheck(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnReadinessCheck(id: String, initializer: @AwsCdkDsl CfnReadinessCheck.Builder.() -> Unit = {}): CfnReadinessCheck = CfnReadinessCheck.Builder.create(this, id).apply(initializer).build()
