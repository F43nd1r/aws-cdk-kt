package com.faendir.awscdkkt.generated.services.mpa

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mpa.CfnIdentitySource
import software.amazon.awscdk.services.mpa.CfnIdentitySourceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIdentitySource(
  id: String,
  props: CfnIdentitySourceProps,
  initializer: @AwsCdkDsl CfnIdentitySource.() -> Unit = {},
): CfnIdentitySource = CfnIdentitySource(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIdentitySource(id: String, initializer: @AwsCdkDsl CfnIdentitySource.Builder.() -> Unit = {}): CfnIdentitySource = CfnIdentitySource.Builder.create(this, id).apply(initializer).build()
