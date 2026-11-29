package com.faendir.awscdkkt.generated.services.mediatailor

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediatailor.CfnSourceLocation
import software.amazon.awscdk.services.mediatailor.CfnSourceLocationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSourceLocation(
  id: String,
  props: CfnSourceLocationProps,
  initializer: @AwsCdkDsl CfnSourceLocation.() -> Unit = {},
): CfnSourceLocation = CfnSourceLocation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSourceLocation(id: String, initializer: @AwsCdkDsl CfnSourceLocation.Builder.() -> Unit = {}): CfnSourceLocation = CfnSourceLocation.Builder.create(this, id).apply(initializer).build()
