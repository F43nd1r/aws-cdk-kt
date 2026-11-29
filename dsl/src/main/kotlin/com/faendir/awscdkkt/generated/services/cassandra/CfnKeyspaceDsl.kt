package com.faendir.awscdkkt.generated.services.cassandra

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cassandra.CfnKeyspace
import software.amazon.awscdk.services.cassandra.CfnKeyspaceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnKeyspace(id: String, initializer: @AwsCdkDsl CfnKeyspace.() -> Unit = {}): CfnKeyspace = CfnKeyspace(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnKeyspace(
  id: String,
  props: CfnKeyspaceProps,
  initializer: @AwsCdkDsl CfnKeyspace.() -> Unit = {},
): CfnKeyspace = CfnKeyspace(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnKeyspace(id: String, initializer: @AwsCdkDsl CfnKeyspace.Builder.() -> Unit = {}): CfnKeyspace = CfnKeyspace.Builder.create(this, id).apply(initializer).build()
