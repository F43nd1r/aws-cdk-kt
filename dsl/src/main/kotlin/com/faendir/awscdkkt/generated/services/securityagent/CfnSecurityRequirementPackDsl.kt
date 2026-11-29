package com.faendir.awscdkkt.generated.services.securityagent

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.securityagent.CfnSecurityRequirementPack
import software.amazon.awscdk.services.securityagent.CfnSecurityRequirementPackProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSecurityRequirementPack(
  id: String,
  props: CfnSecurityRequirementPackProps,
  initializer: @AwsCdkDsl CfnSecurityRequirementPack.() -> Unit = {},
): CfnSecurityRequirementPack = CfnSecurityRequirementPack(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSecurityRequirementPack(id: String, initializer: @AwsCdkDsl CfnSecurityRequirementPack.Builder.() -> Unit = {}): CfnSecurityRequirementPack = CfnSecurityRequirementPack.Builder.create(this, id).apply(initializer).build()
