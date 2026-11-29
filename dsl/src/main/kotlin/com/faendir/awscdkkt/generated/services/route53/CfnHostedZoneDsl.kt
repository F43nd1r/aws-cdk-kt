package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.CfnHostedZone
import software.amazon.awscdk.services.route53.CfnHostedZoneProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnHostedZone(id: String, initializer: @AwsCdkDsl CfnHostedZone.() -> Unit = {}): CfnHostedZone = CfnHostedZone(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnHostedZone(
  id: String,
  props: CfnHostedZoneProps,
  initializer: @AwsCdkDsl CfnHostedZone.() -> Unit = {},
): CfnHostedZone = CfnHostedZone(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnHostedZone(id: String, initializer: @AwsCdkDsl CfnHostedZone.Builder.() -> Unit = {}): CfnHostedZone = CfnHostedZone.Builder.create(this, id).apply(initializer).build()
