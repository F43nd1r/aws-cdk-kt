package com.faendir.awscdkkt.generated.services.route53globalresolver

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53globalresolver.CfnGlobalResolver
import software.amazon.awscdk.services.route53globalresolver.CfnGlobalResolverProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnGlobalResolver(
  id: String,
  props: CfnGlobalResolverProps,
  initializer: @AwsCdkDsl CfnGlobalResolver.() -> Unit = {},
): CfnGlobalResolver = CfnGlobalResolver(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnGlobalResolver(id: String, initializer: @AwsCdkDsl CfnGlobalResolver.Builder.() -> Unit = {}): CfnGlobalResolver = CfnGlobalResolver.Builder.create(this, id).apply(initializer).build()
