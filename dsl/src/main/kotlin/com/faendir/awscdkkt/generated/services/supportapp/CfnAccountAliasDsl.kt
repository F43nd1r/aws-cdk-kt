package com.faendir.awscdkkt.generated.services.supportapp

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.supportapp.CfnAccountAlias
import software.amazon.awscdk.services.supportapp.CfnAccountAliasProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAccountAlias(
  id: String,
  props: CfnAccountAliasProps,
  initializer: @AwsCdkDsl CfnAccountAlias.() -> Unit = {},
): CfnAccountAlias = CfnAccountAlias(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAccountAlias(id: String, initializer: @AwsCdkDsl CfnAccountAlias.Builder.() -> Unit = {}): CfnAccountAlias = CfnAccountAlias.Builder.create(this, id).apply(initializer).build()
