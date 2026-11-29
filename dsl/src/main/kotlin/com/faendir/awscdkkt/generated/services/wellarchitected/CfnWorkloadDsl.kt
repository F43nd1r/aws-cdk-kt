package com.faendir.awscdkkt.generated.services.wellarchitected

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wellarchitected.CfnWorkload
import software.amazon.awscdk.services.wellarchitected.CfnWorkloadProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnWorkload(
  id: String,
  props: CfnWorkloadProps,
  initializer: @AwsCdkDsl CfnWorkload.() -> Unit = {},
): CfnWorkload = CfnWorkload(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnWorkload(id: String, initializer: @AwsCdkDsl CfnWorkload.Builder.() -> Unit = {}): CfnWorkload = CfnWorkload.Builder.create(this, id).apply(initializer).build()
