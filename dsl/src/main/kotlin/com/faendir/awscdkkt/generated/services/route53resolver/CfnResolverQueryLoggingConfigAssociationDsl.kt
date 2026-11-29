package com.faendir.awscdkkt.generated.services.route53resolver

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53resolver.CfnResolverQueryLoggingConfigAssociation
import software.amazon.awscdk.services.route53resolver.CfnResolverQueryLoggingConfigAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResolverQueryLoggingConfigAssociation(id: String, initializer: @AwsCdkDsl CfnResolverQueryLoggingConfigAssociation.() -> Unit = {}): CfnResolverQueryLoggingConfigAssociation = CfnResolverQueryLoggingConfigAssociation(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnResolverQueryLoggingConfigAssociation(
  id: String,
  props: CfnResolverQueryLoggingConfigAssociationProps,
  initializer: @AwsCdkDsl CfnResolverQueryLoggingConfigAssociation.() -> Unit = {},
): CfnResolverQueryLoggingConfigAssociation = CfnResolverQueryLoggingConfigAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnResolverQueryLoggingConfigAssociation(id: String, initializer: @AwsCdkDsl CfnResolverQueryLoggingConfigAssociation.Builder.() -> Unit = {}): CfnResolverQueryLoggingConfigAssociation = CfnResolverQueryLoggingConfigAssociation.Builder.create(this, id).apply(initializer).build()
