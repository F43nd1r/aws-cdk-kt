package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnDomainAccessGrantForOrganization
import software.amazon.awscdk.services.cloudwatch.CfnDomainAccessGrantForOrganizationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDomainAccessGrantForOrganization(
  id: String,
  props: CfnDomainAccessGrantForOrganizationProps,
  initializer: @AwsCdkDsl CfnDomainAccessGrantForOrganization.() -> Unit = {},
): CfnDomainAccessGrantForOrganization = CfnDomainAccessGrantForOrganization(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDomainAccessGrantForOrganization(id: String, initializer: @AwsCdkDsl CfnDomainAccessGrantForOrganization.Builder.() -> Unit = {}): CfnDomainAccessGrantForOrganization = CfnDomainAccessGrantForOrganization.Builder.create(this, id).apply(initializer).build()
