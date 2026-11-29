package com.faendir.awscdkkt.generated.services.entityresolution

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.entityresolution.CfnIdNamespace
import software.amazon.awscdk.services.entityresolution.CfnIdNamespaceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIdNamespace(
  id: String,
  props: CfnIdNamespaceProps,
  initializer: @AwsCdkDsl CfnIdNamespace.() -> Unit = {},
): CfnIdNamespace = CfnIdNamespace(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIdNamespace(id: String, initializer: @AwsCdkDsl CfnIdNamespace.Builder.() -> Unit = {}): CfnIdNamespace = CfnIdNamespace.Builder.create(this, id).apply(initializer).build()
