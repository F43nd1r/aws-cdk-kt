package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.CfnHealthCheckSource
import software.amazon.awscdk.services.route53.CfnHealthCheckSourceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnHealthCheckSource(
  id: String,
  props: CfnHealthCheckSourceProps,
  initializer: @AwsCdkDsl CfnHealthCheckSource.() -> Unit = {},
): CfnHealthCheckSource = CfnHealthCheckSource(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnHealthCheckSource(id: String, initializer: @AwsCdkDsl CfnHealthCheckSource.Builder.() -> Unit = {}): CfnHealthCheckSource = CfnHealthCheckSource.Builder.create(this, id).apply(initializer).build()
