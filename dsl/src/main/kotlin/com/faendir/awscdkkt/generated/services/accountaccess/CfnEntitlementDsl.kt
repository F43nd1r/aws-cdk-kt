package com.faendir.awscdkkt.generated.services.accountaccess

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.accountaccess.CfnEntitlement
import software.amazon.awscdk.services.accountaccess.CfnEntitlementProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEntitlement(
  id: String,
  props: CfnEntitlementProps,
  initializer: @AwsCdkDsl CfnEntitlement.() -> Unit = {},
): CfnEntitlement = CfnEntitlement(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEntitlement(id: String, initializer: @AwsCdkDsl CfnEntitlement.Builder.() -> Unit = {}): CfnEntitlement = CfnEntitlement.Builder.create(this, id).apply(initializer).build()
