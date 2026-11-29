package com.faendir.awscdkkt.generated.services.networksecuritymanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.networksecuritymanager.CfnScope
import software.amazon.awscdk.services.networksecuritymanager.CfnScopeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnScope(
  id: String,
  props: CfnScopeProps,
  initializer: @AwsCdkDsl CfnScope.() -> Unit = {},
): CfnScope = CfnScope(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnScope(id: String, initializer: @AwsCdkDsl CfnScope.Builder.() -> Unit = {}): CfnScope = CfnScope.Builder.create(this, id).apply(initializer).build()
