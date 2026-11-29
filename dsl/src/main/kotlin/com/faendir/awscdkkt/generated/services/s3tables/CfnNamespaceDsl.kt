package com.faendir.awscdkkt.generated.services.s3tables

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.s3tables.CfnNamespace
import software.amazon.awscdk.services.s3tables.CfnNamespaceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnNamespace(
  id: String,
  props: CfnNamespaceProps,
  initializer: @AwsCdkDsl CfnNamespace.() -> Unit = {},
): CfnNamespace = CfnNamespace(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnNamespace(id: String, initializer: @AwsCdkDsl CfnNamespace.Builder.() -> Unit = {}): CfnNamespace = CfnNamespace.Builder.create(this, id).apply(initializer).build()
