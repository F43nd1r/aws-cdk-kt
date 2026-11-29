package com.faendir.awscdkkt.generated.services.route53resolver

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53resolver.CfnResolverQueryLoggingConfig
import software.amazon.awscdk.services.route53resolver.CfnResolverQueryLoggingConfigProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResolverQueryLoggingConfig(id: String, initializer: @AwsCdkDsl CfnResolverQueryLoggingConfig.() -> Unit = {}): CfnResolverQueryLoggingConfig = CfnResolverQueryLoggingConfig(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResolverQueryLoggingConfig(
  id: String,
  props: CfnResolverQueryLoggingConfigProps,
  initializer: @AwsCdkDsl CfnResolverQueryLoggingConfig.() -> Unit = {},
): CfnResolverQueryLoggingConfig = CfnResolverQueryLoggingConfig(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnResolverQueryLoggingConfig(id: String, initializer: @AwsCdkDsl CfnResolverQueryLoggingConfig.Builder.() -> Unit = {}): CfnResolverQueryLoggingConfig = CfnResolverQueryLoggingConfig.Builder.create(this, id).apply(initializer).build()
