package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.CfnDomainName
import software.amazon.awscdk.services.apigateway.CfnDomainNameProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDomainName(id: String, initializer: @AwsCdkDsl CfnDomainName.() -> Unit = {}): CfnDomainName = CfnDomainName(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDomainName(
  id: String,
  props: CfnDomainNameProps,
  initializer: @AwsCdkDsl CfnDomainName.() -> Unit = {},
): CfnDomainName = CfnDomainName(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDomainName(id: String, initializer: @AwsCdkDsl CfnDomainName.Builder.() -> Unit = {}): CfnDomainName = CfnDomainName.Builder.create(this, id).apply(initializer).build()
