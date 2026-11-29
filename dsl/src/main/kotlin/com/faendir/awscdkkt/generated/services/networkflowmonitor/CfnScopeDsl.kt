package com.faendir.awscdkkt.generated.services.networkflowmonitor

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.networkflowmonitor.CfnScope
import software.amazon.awscdk.services.networkflowmonitor.CfnScopeProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnScope(
  id: String,
  props: CfnScopeProps,
  initializer: @AwsCdkDsl CfnScope.() -> Unit = {},
): CfnScope = CfnScope(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnScope(id: String, initializer: @AwsCdkDsl CfnScope.Builder.() -> Unit = {}): CfnScope = CfnScope.Builder.create(this, id).apply(initializer).build()
