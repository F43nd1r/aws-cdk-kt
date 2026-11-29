package com.faendir.awscdkkt.generated.services.appmesh

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appmesh.CfnMesh
import software.amazon.awscdk.services.appmesh.CfnMeshProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnMesh(id: String, initializer: @AwsCdkDsl CfnMesh.() -> Unit = {}): CfnMesh = CfnMesh(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnMesh(
  id: String,
  props: CfnMeshProps,
  initializer: @AwsCdkDsl CfnMesh.() -> Unit = {},
): CfnMesh = CfnMesh(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnMesh(id: String, initializer: @AwsCdkDsl CfnMesh.Builder.() -> Unit = {}): CfnMesh = CfnMesh.Builder.create(this, id).apply(initializer).build()
