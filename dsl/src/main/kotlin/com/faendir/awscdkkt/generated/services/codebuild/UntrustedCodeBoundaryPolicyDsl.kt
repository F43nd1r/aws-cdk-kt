package com.faendir.awscdkkt.generated.services.codebuild

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.codebuild.UntrustedCodeBoundaryPolicy
import software.amazon.awscdk.services.codebuild.UntrustedCodeBoundaryPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.untrustedCodeBoundaryPolicy(id: String, initializer: @AwsCdkDsl UntrustedCodeBoundaryPolicy.() -> Unit = {}): UntrustedCodeBoundaryPolicy = UntrustedCodeBoundaryPolicy(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.untrustedCodeBoundaryPolicy(
  id: String,
  props: UntrustedCodeBoundaryPolicyProps,
  initializer: @AwsCdkDsl UntrustedCodeBoundaryPolicy.() -> Unit = {},
): UntrustedCodeBoundaryPolicy = UntrustedCodeBoundaryPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildUntrustedCodeBoundaryPolicy(id: String, initializer: @AwsCdkDsl UntrustedCodeBoundaryPolicy.Builder.() -> Unit = {}): UntrustedCodeBoundaryPolicy = UntrustedCodeBoundaryPolicy.Builder.create(this, id).apply(initializer).build()
