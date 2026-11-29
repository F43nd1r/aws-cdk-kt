package com.faendir.awscdkkt.generated.services.rtbfabric

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.rtbfabric.CfnLink
import software.amazon.awscdk.services.rtbfabric.CfnLinkProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLink(
  id: String,
  props: CfnLinkProps,
  initializer: @AwsCdkDsl CfnLink.() -> Unit = {},
): CfnLink = CfnLink(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLink(id: String, initializer: @AwsCdkDsl CfnLink.Builder.() -> Unit = {}): CfnLink = CfnLink.Builder.create(this, id).apply(initializer).build()
