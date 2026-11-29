package com.faendir.awscdkkt.generated.services.mediatailor

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediatailor.CfnLiveSource
import software.amazon.awscdk.services.mediatailor.CfnLiveSourceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLiveSource(
  id: String,
  props: CfnLiveSourceProps,
  initializer: @AwsCdkDsl CfnLiveSource.() -> Unit = {},
): CfnLiveSource = CfnLiveSource(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLiveSource(id: String, initializer: @AwsCdkDsl CfnLiveSource.Builder.() -> Unit = {}): CfnLiveSource = CfnLiveSource.Builder.create(this, id).apply(initializer).build()
