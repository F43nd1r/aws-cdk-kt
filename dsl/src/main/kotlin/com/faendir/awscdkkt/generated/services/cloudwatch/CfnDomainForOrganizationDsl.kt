package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnDomainForOrganization
import software.amazon.awscdk.services.cloudwatch.CfnDomainForOrganizationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDomainForOrganization(
  id: String,
  props: CfnDomainForOrganizationProps,
  initializer: @AwsCdkDsl CfnDomainForOrganization.() -> Unit = {},
): CfnDomainForOrganization = CfnDomainForOrganization(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDomainForOrganization(id: String, initializer: @AwsCdkDsl CfnDomainForOrganization.Builder.() -> Unit = {}): CfnDomainForOrganization = CfnDomainForOrganization.Builder.create(this, id).apply(initializer).build()
