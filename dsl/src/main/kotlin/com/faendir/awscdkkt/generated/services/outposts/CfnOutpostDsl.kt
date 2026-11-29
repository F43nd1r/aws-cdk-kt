package com.faendir.awscdkkt.generated.services.outposts

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.outposts.CfnOutpost
import software.amazon.awscdk.services.outposts.CfnOutpostProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnOutpost(
  id: String,
  props: CfnOutpostProps,
  initializer: @AwsCdkDsl CfnOutpost.() -> Unit = {},
): CfnOutpost = CfnOutpost(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnOutpost(id: String, initializer: @AwsCdkDsl CfnOutpost.Builder.() -> Unit = {}): CfnOutpost = CfnOutpost.Builder.create(this, id).apply(initializer).build()
