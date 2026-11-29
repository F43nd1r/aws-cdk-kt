package com.faendir.awscdkkt.generated.services.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.logs.CfnTransformer
import software.amazon.awscdk.services.logs.CfnTransformerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTransformer(
  id: String,
  props: CfnTransformerProps,
  initializer: @AwsCdkDsl CfnTransformer.() -> Unit = {},
): CfnTransformer = CfnTransformer(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTransformer(id: String, initializer: @AwsCdkDsl CfnTransformer.Builder.() -> Unit = {}): CfnTransformer = CfnTransformer.Builder.create(this, id).apply(initializer).build()
