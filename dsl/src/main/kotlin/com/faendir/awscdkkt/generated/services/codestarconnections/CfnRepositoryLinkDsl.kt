package com.faendir.awscdkkt.generated.services.codestarconnections

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.codestarconnections.CfnRepositoryLink
import software.amazon.awscdk.services.codestarconnections.CfnRepositoryLinkProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRepositoryLink(
  id: String,
  props: CfnRepositoryLinkProps,
  initializer: @AwsCdkDsl CfnRepositoryLink.() -> Unit = {},
): CfnRepositoryLink = CfnRepositoryLink(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRepositoryLink(id: String, initializer: @AwsCdkDsl CfnRepositoryLink.Builder.() -> Unit = {}): CfnRepositoryLink = CfnRepositoryLink.Builder.create(this, id).apply(initializer).build()
