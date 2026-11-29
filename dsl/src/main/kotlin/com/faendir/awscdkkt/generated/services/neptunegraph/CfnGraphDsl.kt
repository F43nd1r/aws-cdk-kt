package com.faendir.awscdkkt.generated.services.neptunegraph

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.neptunegraph.CfnGraph
import software.amazon.awscdk.services.neptunegraph.CfnGraphProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnGraph(
  id: String,
  props: CfnGraphProps,
  initializer: @AwsCdkDsl CfnGraph.() -> Unit = {},
): CfnGraph = CfnGraph(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnGraph(id: String, initializer: @AwsCdkDsl CfnGraph.Builder.() -> Unit = {}): CfnGraph = CfnGraph.Builder.create(this, id).apply(initializer).build()
